# Библиотечный каталог - практическая работа №2

Автономное приложение для практической работы №2 на Spring Boot, Spring MVC, Hibernate и PostgreSQL. Оно реализует трёхслойную архитектуру для ведения категорий и книг. Исходный код продолжается в работах №3 и №4, поэтому после сборки запускается итоговый JAR, в котором сохранён функционал этой работы.

## Требования работы

| Требование | Реализация |
| --- | --- |
| Две предметные сущности | `Category` и `Book` с отношением "одна категория - много книг" |
| Скрипты БД | `database/schema.sql` и `database/seed.sql` |
| Слой данных и Hibernate | JPA-аннотации в `entity`, репозитории Spring Data JPA в `repository` |
| Бизнес-слой Spring Beans | `@Service`-реализации в `service`, транзакции `@Transactional` |
| Представление Spring MVC | Контроллеры в `web`, HTML-шаблоны Thymeleaf в `templates` |
| CRUD | Создание, просмотр, изменение и удаление категорий и книг |

## Структура

```text
src/main/java/ru/aks/library/
├── entity/       Hibernate-сущности
├── repository/   Spring Data JPA-репозитории
├── service/      Spring Beans с бизнес-логикой
└── web/          Spring MVC-контроллеры и формы
src/main/resources/
├── templates/    Thymeleaf-шаблоны
├── static/       CSS
└── application.properties
database/         SQL-схема и начальные данные
```

## Подготовка PostgreSQL

Приложение использует базу `library_db` и пользователя `library_app` с паролем `library_app`. Если эти объекты уже созданы для первой работы, повторно создавать их не нужно.

Если база ещё не заполнена, из корня проекта выполните:

```powershell
$env:PGPASSWORD = 'library_app'
psql -U library_app -d library_db -f database\schema.sql
psql -U library_app -d library_db -f database\seed.sql
```

Команда `psql` должна быть доступна в переменной `PATH`. Настройки подключения находятся в `src/main/resources/application.properties`.

## Сборка и запуск

Приложение не требует GlassFish: Spring Boot упаковывает встроенный веб-сервер в исполняемый JAR.

```powershell
cd library-spring
mvn clean package
java -jar target\library-spring-jms.jar
```

После старта откройте `http://localhost:8081/`.

Порт 8081 задан намеренно: GlassFish из первой работы использует порт 8080. Чтобы остановить Spring-приложение, нажмите `Ctrl+C` в окне, где запущена команда `java -jar`.

## Проверка CRUD

1. Добавьте и измените категорию на странице "Категории".
2. Добавьте книгу, выбрав категорию, затем измените книгу.
3. Удалите книгу и категорию. При попытке удалить категорию с книгами приложение выводит сообщение и сохраняет данные.

Скриншоты локальной проверки CRUD находятся в `../../evidence/practice-2/`.
