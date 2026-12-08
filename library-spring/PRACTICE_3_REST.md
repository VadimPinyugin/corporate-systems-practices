# Практическая работа №3 - RESTful веб-сервис

## Выбор технологии

Для продолжения выбран Spring REST, а не JAX-RS.

| Критерий | JAX-RS | Spring REST | Решение |
| --- | --- | --- | --- |
| Модель программирования | Стандарт Jakarta EE, ресурсы обычно описываются через `@Path` | Контроллеры Spring MVC, маршруты через `@RequestMapping` и его специализированные аннотации | Spring REST сохраняет уже созданный MVC-проект |
| Интеграция с приложением №2 | Потребовалась бы отдельная интеграция в текущем приложении | Использует те же Spring Beans, сервисы, валидацию и обработку транзакций | Нет дублирования бизнес-слоя |
| Запуск | Обычно требуется совместимый Jakarta EE-сервер | Встроенный Tomcat упакован в JAR | Одна команда `java -jar` |
| Дальнейшее развитие | Подходит для Jakarta EE-стека | Естественно дополняет Spring MVC и Spring Data JPA | Выбран Spring REST |

## Запуск

Подготовьте базу данных по инструкции из `PRACTICE_2.md`, затем один раз выполните миграцию `database/04-jms-audit.sql`, как указано в `PRACTICE_4_JMS.md`. Исходный код проекта развивается последовательно, поэтому итоговый JAR включает REST API этой работы.

```powershell
cd library-spring
mvn clean package
java -jar target\library-spring-jms.jar
```

Приложение доступно по адресу `http://localhost:8081/`.

## API

Базовый адрес: `http://localhost:8081/api`.

| Метод | Адрес | Описание |
| --- | --- | --- |
| `GET` | `/books` | Все книги |
| `GET` | `/books/{id}` | Одна книга |
| `POST` | `/books` | Создать книгу |
| `PUT` | `/books/{id}` | Изменить книгу |
| `DELETE` | `/books/{id}` | Удалить книгу |
| `GET` | `/categories` | Все категории |
| `GET` | `/categories/{id}` | Одна категория |
| `POST` | `/categories` | Создать категорию |
| `PUT` | `/categories/{id}` | Изменить категорию |
| `DELETE` | `/categories/{id}` | Удалить категорию |

`GET`-запрос без параметров возвращает JSON. Для XML передайте заголовок `Accept: application/xml` или добавьте `?format=xml`. Параметр удобен для просмотра XML в браузере.

## Форматы

JSON книги:

```json
{
  "title": "Архитектура ПО",
  "authorName": "Лен Басс",
  "isbn": "978-5-4461-0928-0",
  "publishedYear": 2021,
  "categoryId": 2
}
```

XML книги:

```xml
<book>
  <title>Архитектура ПО</title>
  <authorName>Лен Басс</authorName>
  <isbn>978-5-4461-0928-0</isbn>
  <publishedYear>2021</publishedYear>
  <categoryId>2</categoryId>
</book>
```

JSON категории:

```json
{
  "name": "Архитектура ПО",
  "description": "Книги о проектировании программных систем"
}
```

XML категории:

```xml
<category>
  <name>Архитектура ПО</name>
  <description>Книги о проектировании программных систем</description>
</category>
```

## Примеры запросов

```powershell
# Получить JSON
Invoke-RestMethod http://localhost:8081/api/books

# Открыть XML в браузере с XSL-представлением
Start-Process 'http://localhost:8081/api/books?format=xml'

# Создать категорию из JSON
Invoke-RestMethod http://localhost:8081/api/categories `
  -Method Post -ContentType 'application/json' `
  -Body '{"name":"Новая категория","description":"Тестовые данные"}'

# Создать книгу из XML
$xml = '<book><title>Новая книга</title><authorName>Автор</authorName><isbn>978-5-00000-000-0</isbn><publishedYear>2024</publishedYear><categoryId>1</categoryId></book>'
Invoke-RestMethod http://localhost:8081/api/books `
  -Method Post -ContentType 'application/xml' -Headers @{Accept='application/xml'} -Body $xml
```

## XSL-преобразование

XML-ответы содержат инструкцию вида:

```xml
<?xml-stylesheet type="text/xsl" href="/xsl/books.xsl"?>
```

Она добавляется после XML-декларации и до корневого элемента. Статические файлы `books.xsl`, `book.xsl`, `categories.xsl` и `category.xsl` находятся в `src/main/resources/static/xsl`. Они отображают данные в HTML и дают ссылки на связанные сущности и их списки.

Локальная проверка JSON и XML, включая XSL-навигацию, зафиксирована в `../../evidence/practice-3/`.
