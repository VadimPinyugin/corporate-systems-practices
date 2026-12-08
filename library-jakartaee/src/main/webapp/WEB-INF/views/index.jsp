<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Библиотечный каталог</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head>
<body>
<main class="home">
    <p class="eyebrow">Jakarta EE · практическая работа №1</p>
    <h1>Библиотечный каталог</h1>
    <p>Трёхслойное приложение для ведения категорий и книг.</p>
    <nav class="actions">
        <a class="button" href="${pageContext.request.contextPath}/books">Открыть книги</a>
        <a class="button button-secondary" href="${pageContext.request.contextPath}/categories">Открыть категории</a>
    </nav>
</main>
</body>
</html>
