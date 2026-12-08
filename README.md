# Корпоративные системы - практические работы

Репозиторий содержит четыре взаимосвязанные практические работы по дисциплине "Корпоративные системы". Предметная область - библиотечный каталог.

## Состав репозитория

| Работа | Каталог | Описание |
| --- | --- | --- |
| Практика 1 | `library-jakartaee` | Jakarta EE, EJB, JPA, JSP и GlassFish |
| Практика 2 | `library-spring` | Spring Boot, Spring MVC, Hibernate и Thymeleaf |
| Практика 3 | `library-spring` | REST API с JSON, XML и XSL |
| Практика 4 | `library-spring` | JMS, журнал изменений и email-уведомления |

Работы 2-4 развиваются в одном Spring-проекте. Его исходный код представляет итоговую версию практики 4 и содержит возможности практик 2 и 3.

Подробные инструкции находятся в файлах:

- `library-jakartaee/PRACTICE_1.md`
- `library-spring/PRACTICE_2.md`
- `library-spring/PRACTICE_3_REST.md`
- `library-spring/PRACTICE_4_JMS.md`

Результаты запуска и скриншоты находятся в `evidence/README.md`.

## Требования для проверки

- JDK 21
- Maven 3.9 или новее
- PostgreSQL 16 или новее, команда `psql` доступна в `PATH`
- Eclipse GlassFish 7 и JDBC-драйвер PostgreSQL - только для практики 1

## Быстрый запуск итоговой версии практики 4

1. Создайте пользователя и базу данных PostgreSQL:

```sql
CREATE USER library_app WITH PASSWORD 'library_app';
CREATE DATABASE library_db OWNER library_app;
```

2. В корне репозитория выполните:

```powershell
cd library-spring
$env:PGPASSWORD = 'library_app'
psql -U library_app -d library_db -f database\schema.sql
psql -U library_app -d library_db -f database\seed.sql
psql -U library_app -d library_db -f database\04-jms-audit.sql
mvn clean package
java -jar target\library-spring-jms.jar
```

3. Откройте `http://localhost:8081/`.

4. Создайте или удалите книгу, затем в другом окне PowerShell проверьте журнал:

```powershell
$env:PGPASSWORD = 'library_app'
psql -U library_app -d library_db -c 'SELECT id, occurred_at, operation, entity_type, entity_id, details FROM change_log ORDER BY id DESC;'
```

В таблице `change_log` появятся события `CREATE`, `UPDATE` или `DELETE`.

## Email-уведомления

Отправка писем отключена по умолчанию, поскольку SMTP-пароли и адреса получателей не хранятся в репозитории. Для проверки уведомлений задайте переменные окружения SMTP из `library-spring/PRACTICE_4_JMS.md` перед запуском приложения.
