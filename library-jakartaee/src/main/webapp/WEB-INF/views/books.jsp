<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.List,ru.aks.library.entity.Book,ru.aks.library.entity.Category,ru.aks.library.web.Html" %>
<%
    List<Book> books = (List<Book>) request.getAttribute("books");
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    Book book = (Book) request.getAttribute("book");
    boolean editing = book != null;
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Книги · Библиотечный каталог</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head>
<body>
<header><a href="${pageContext.request.contextPath}/">Библиотечный каталог</a><nav><a class="active" href="${pageContext.request.contextPath}/books">Книги</a><a href="${pageContext.request.contextPath}/categories">Категории</a></nav></header>
<main>
    <h1>Книги</h1>
    <% if (request.getAttribute("success") != null) { %><p class="notice success"><%= Html.escape((String) request.getAttribute("success")) %></p><% } %>
    <% if (request.getAttribute("error") != null) { %><p class="notice error"><%= Html.escape((String) request.getAttribute("error")) %></p><% } %>
    <% if (categories.isEmpty()) { %><p class="notice error">Сначала создайте хотя бы одну категорию.</p><% } %>
    <section class="grid">
        <form class="panel" method="post" action="${pageContext.request.contextPath}/books">
            <input type="hidden" name="action" value="<%= editing ? "update" : "create" %>">
            <% if (editing) { %><input type="hidden" name="id" value="<%= book.getId() %>"><% } %>
            <h2><%= editing ? "Изменить книгу" : "Новая книга" %></h2>
            <label>Название<input name="title" maxlength="200" required value="<%= editing ? Html.escape(book.getTitle()) : "" %>"></label>
            <label>Автор<input name="authorName" maxlength="150" required value="<%= editing ? Html.escape(book.getAuthorName()) : "" %>"></label>
            <label>ISBN<input name="isbn" maxlength="17" required value="<%= editing ? Html.escape(book.getIsbn()) : "" %>"></label>
            <label>Год издания<input type="number" name="publishedYear" min="1450" max="2100" required value="<%= editing ? book.getPublishedYear() : "" %>"></label>
            <label>Категория<select name="categoryId" required <%= categories.isEmpty() ? "disabled" : "" %>><option value="">Выберите категорию</option><% for (Category item : categories) { boolean selected = editing && item.getId().equals(book.getCategory().getId()); %><option value="<%= item.getId() %>" <%= selected ? "selected" : "" %>><%= Html.escape(item.getName()) %></option><% } %></select></label>
            <button type="submit" <%= categories.isEmpty() ? "disabled" : "" %>><%= editing ? "Сохранить" : "Добавить" %></button>
            <% if (editing) { %><a class="link-button" href="${pageContext.request.contextPath}/books">Отмена</a><% } %>
        </form>
        <section class="panel"><h2>Список книг</h2>
            <% if (books.isEmpty()) { %><p>Книг пока нет.</p><% } else { %>
            <table><thead><tr><th>Название</th><th>Автор</th><th>ISBN</th><th>Год</th><th>Категория</th><th>Действия</th></tr></thead><tbody>
            <% for (Book item : books) { %><tr><td><%= Html.escape(item.getTitle()) %></td><td><%= Html.escape(item.getAuthorName()) %></td><td><%= Html.escape(item.getIsbn()) %></td><td><%= item.getPublishedYear() %></td><td><%= Html.escape(item.getCategory().getName()) %></td><td class="row-actions"><a href="${pageContext.request.contextPath}/books?edit=<%= item.getId() %>">Изменить</a><form method="post" action="${pageContext.request.contextPath}/books"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="<%= item.getId() %>"><button class="danger" type="submit">Удалить</button></form></td></tr><% } %>
            </tbody></table><% } %>
        </section>
    </section>
</main>
</body>
</html>
