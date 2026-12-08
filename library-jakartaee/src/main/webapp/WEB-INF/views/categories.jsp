<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.List,ru.aks.library.entity.Category,ru.aks.library.web.Html" %>
<%
    List<Category> categories = (List<Category>) request.getAttribute("categories");
    Category category = (Category) request.getAttribute("category");
    boolean editing = category != null;
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Категории · Библиотечный каталог</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/app.css">
</head>
<body>
<header><a href="${pageContext.request.contextPath}/">Библиотечный каталог</a><nav><a href="${pageContext.request.contextPath}/books">Книги</a><a class="active" href="${pageContext.request.contextPath}/categories">Категории</a></nav></header>
<main>
    <h1>Категории</h1>
    <% if (request.getAttribute("success") != null) { %><p class="notice success"><%= Html.escape((String) request.getAttribute("success")) %></p><% } %>
    <% if (request.getAttribute("error") != null) { %><p class="notice error"><%= Html.escape((String) request.getAttribute("error")) %></p><% } %>
    <section class="grid">
        <form class="panel" method="post" action="${pageContext.request.contextPath}/categories">
            <input type="hidden" name="action" value="<%= editing ? "update" : "create" %>">
            <% if (editing) { %><input type="hidden" name="id" value="<%= category.getId() %>"><% } %>
            <h2><%= editing ? "Изменить категорию" : "Новая категория" %></h2>
            <label>Название<input name="name" maxlength="100" required value="<%= editing ? Html.escape(category.getName()) : "" %>"></label>
            <label>Описание<textarea name="description" maxlength="500" required><%= editing ? Html.escape(category.getDescription()) : "" %></textarea></label>
            <button type="submit"><%= editing ? "Сохранить" : "Добавить" %></button>
            <% if (editing) { %><a class="link-button" href="${pageContext.request.contextPath}/categories">Отмена</a><% } %>
        </form>
        <section class="panel"><h2>Список категорий</h2>
            <% if (categories.isEmpty()) { %><p>Категорий пока нет.</p><% } else { %>
            <table><thead><tr><th>Название</th><th>Описание</th><th>Действия</th></tr></thead><tbody>
            <% for (Category item : categories) { %><tr><td><%= Html.escape(item.getName()) %></td><td><%= Html.escape(item.getDescription()) %></td><td class="row-actions"><a href="${pageContext.request.contextPath}/categories?edit=<%= item.getId() %>">Изменить</a><form method="post" action="${pageContext.request.contextPath}/categories"><input type="hidden" name="action" value="delete"><input type="hidden" name="id" value="<%= item.getId() %>"><button class="danger" type="submit">Удалить</button></form></td></tr><% } %>
            </tbody></table><% } %>
        </section>
    </section>
</main>
</body>
</html>
