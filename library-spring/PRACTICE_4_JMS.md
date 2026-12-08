# Практическая работа №4 - Java Message Service

## Архитектурное решение

В качестве JMS-брокера используется встроенный Apache ActiveMQ Artemis. При запуске приложения он создаёт административный JMS-объект `library.changes` типа **Topic**. Topic выбран вместо Queue: каждое изменение должно получить два независимых потребителя - аудит и уведомления. Очередь доставила бы одно сообщение только одному из конкурирующих потребителей.

Сообщение имеет тип JMS `TextMessage`. Его тело - JSON по схеме `library.change.v1`; свойства `schema`, `entityType` и `operation` дублируют главные поля для проверки и маршрутизации. Сообщение несёт операцию, тип и id сущности, момент времени и снимок изменённых данных.

## Выполнение требований

| Требование | Реализация |
| --- | --- |
| Новая таблица БД | `change_log`, миграция `database/04-jms-audit.sql` |
| JMS административный объект | Тема Artemis `library.changes`, объявлена в `application.properties` |
| Отправка при изменениях | `ChangePublisher` публикует событие после успешной транзакции создания, изменения или удаления `Book`/`Category` |
| MDP аудита | `AuditMessageListener` проверяет тип/схему `TextMessage` и записывает строку `change_log` |
| Условие уведомления | Удаление любой сущности `Book` - событие с повышенным риском потери данных |
| MDP уведомления | `NotificationMessageListener` проверяет условие и отправляет email заданным адресатам |

## Подготовка базы данных

Перед первым запуском четвёртой работы выполните миграцию один раз:

```powershell
cd library-spring
$env:PGPASSWORD = 'library_app'
psql -U library_app -d library_db -f database\04-jms-audit.sql
```

## Запуск и проверка аудита

Остановите ранее запущенный `library-spring-rest-v2.jar`, затем запустите:

```powershell
cd library-spring
java -jar target\library-spring-jms.jar
```

Проверить аудит можно так:

1. Добавьте, измените или удалите книгу/категорию через страницу `http://localhost:8081/` либо REST API.
2. Выполните SQL:

```powershell
$env:PGPASSWORD = 'library_app'
psql -U library_app -d library_db -c 'SELECT id, occurred_at, operation, entity_type, entity_id, details FROM change_log ORDER BY id DESC;'
```

Появится одна строка на каждое изменение. Значение `details` содержит JSON со снимком данных.

Локальная проверка зафиксирована в `../../evidence/practice-4/01-change-log.png`. На скриншоте показаны события `CREATE`, `UPDATE` и `DELETE`.

## Настройка email-уведомлений

По умолчанию отправка почты отключена: в репозитории нет адресов, паролей и других секретов. Чтобы включить её, перед запуском задайте параметры вашего SMTP-провайдера и список получателей:

```powershell
$env:SPRING_MAIL_HOST = 'smtp.example.com'
$env:SPRING_MAIL_PORT = '587'
$env:SPRING_MAIL_USERNAME = 'your-login@example.com'
$env:SPRING_MAIL_PASSWORD = 'SMTP_PASSWORD_OR_APP_PASSWORD'
$env:SPRING_MAIL_PROPERTIES_MAIL_SMTP_AUTH = 'true'
$env:SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE = 'true'
$env:APP_NOTIFICATIONS_ENABLED = 'true'
$env:APP_NOTIFICATION_RECIPIENTS = 'recipient1@example.com,recipient2@example.com'
$env:APP_NOTIFICATION_FROM = 'your-login@example.com'
java -jar target\library-spring-jms.jar
```

`APP_NOTIFICATION_FROM` должен содержать полный адрес ящика SMTP-отправителя. После настройки удалите тестовую книгу через веб-интерфейс или `DELETE /api/books/{id}`. Тема доставит одно и то же сообщение аудитору и обработчику уведомлений; последний отправит письмо. Не добавляйте реальные пароли в `application.properties` или исходный код.

Для Яндекс Почты в проверенном варианте использовались `smtp.yandex.ru`, порт `465`, `SPRING_MAIL_PROPERTIES_MAIL_SMTP_SSL_ENABLE=true` и `SPRING_MAIL_PROPERTIES_MAIL_SMTP_STARTTLS_ENABLE=false`. Логин SMTP может отличаться от полного адреса, поэтому полный адрес отправителя нужно всегда указывать отдельно в `APP_NOTIFICATION_FROM`.

В `../../evidence/practice-4/02-jms-consumers.png` показано, что событие удаления книги получено обоими потребителями: `AuditMessageListener` и `NotificationMessageListener`. В зафиксированном запуске почта отключена, поэтому второй обработчик корректно записал это в журнал, не пытаясь отправить письмо.

Реальная доставка после настройки Яндекс SMTP подтверждена скриншотом `../../evidence/practice-4/03-email-delivery.png`.
