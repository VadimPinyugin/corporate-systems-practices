# Библиотечный каталог - практическая работа №1

Приложение реализует типовую трёхслойную архитектуру Jakarta EE для ведения библиотечного каталога.

## Выполнение требований

| Требование | Реализация |
| --- | --- |
| Сервер приложений | Eclipse GlassFish 7, Jakarta EE 10 |
| Реляционная СУБД | PostgreSQL 16+ |
| Не менее двух сущностей | `Category` и `Book` с отношением "одна категория - много книг" |
| Скрипт создания и заполнения БД | `database/schema.sql` и `database/seed.sql` |
| Слой данных | JPA-сущности в `entity`, подключённые к `persistence.xml` |
| Бизнес-слой | Локальные сессионные EJB `CategoryServiceBean` и `BookServiceBean` |
| Представление | Сервлеты и JSP в `web` и `src/main/webapp` |
| Добавление, изменение, удаление | Отдельные формы и действия CRUD для книг и категорий |

## Структура

```text
src/main/java/ru/aks/library/
├── entity/     JPA-сущности и связь между ними
├── service/    локальные интерфейсы и @Stateless EJB-компоненты
└── web/        сервлеты, фильтр кодировки и вспомогательные классы
src/main/webapp/
├── WEB-INF/views/  JSP-представления
└── WEB-INF/glassfish-resources.xml  JDBC-ресурс GlassFish
database/       SQL-схема и начальные данные
```

Зависимости направлены только вниз: JSP/сервлеты используют EJB-сервисы, сервисы используют JPA-сущности, а JPA работает с PostgreSQL через управляемый GlassFish JDBC-пул.

## Подготовка PostgreSQL

1. Установите PostgreSQL 16 или новее и добавьте каталог `bin` в `PATH`.
2. Под учётной записью администратора PostgreSQL создайте пользователя и базу данных:

```sql
CREATE USER library_app WITH PASSWORD 'library_app';
CREATE DATABASE library_db OWNER library_app;
```

3. Из корня этого проекта выполните:

```powershell
psql -U library_app -d library_db -f database/schema.sql
psql -U library_app -d library_db -f database/seed.sql
```

Учётные данные и имя базы определены в `src/main/webapp/WEB-INF/glassfish-resources.xml`. Для другого окружения измените этот файл до развёртывания.

## Подготовка GlassFish

1. Скачайте и распакуйте Eclipse GlassFish 7 (Jakarta EE 10).
2. Скачайте JDBC-драйвер PostgreSQL, например `postgresql-42.x.x.jar`, и поместите его в `<GLASSFISH_HOME>/glassfish/lib/`.
3. Укажите JDK 21 через переменную окружения `JAVA_HOME` и перезапустите оболочку.
4. Запустите сервер **не из IDE**:

```powershell
& "<GLASSFISH_HOME>\bin\asadmin.bat" start-domain
```

После запуска административная консоль доступна по адресу `http://localhost:4848`. В ней можно просмотреть созданный при развёртывании JDBC-ресурс `jdbc/library` и пул `LibraryPostgresPool`.

## Сборка и развёртывание

Выполните команды в корне проекта:

```powershell
mvn clean package
& "<GLASSFISH_HOME>\bin\asadmin.bat" deploy --force=true --contextroot library target/library-catalog.war
```

Приложение будет доступно по адресу `http://localhost:8080/library/`.

Для повторного развёртывания после изменения кода:

```powershell
mvn clean package
& "<GLASSFISH_HOME>\bin\asadmin.bat" redeploy target/library-catalog.war
```

## Проверка CRUD

1. Откройте страницу "Категории" и добавьте новую категорию, затем измените её.
2. Откройте страницу "Книги", добавьте книгу в эту категорию и измените данные книги.
3. Удалите книгу, затем категорию. Удаление категории, содержащей книги, должно быть отклонено с понятным сообщением.

Скриншоты GlassFish и локальной проверки CRUD находятся в `../evidence/practice-1/`.

Так проверяются добавление, просмотр, изменение и удаление данных, а также ограничение целостности связи между сущностями.
