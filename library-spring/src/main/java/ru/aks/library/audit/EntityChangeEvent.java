package ru.aks.library.audit;

import ru.aks.library.entity.Book;
import ru.aks.library.entity.Category;

import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.Map;

public record EntityChangeEvent(ChangeOperation operation, String entityType, Long entityId,
                                Instant occurredAt, Map<String, Object> details) {
    public static EntityChangeEvent category(ChangeOperation operation, Category category) {
        Map<String, Object> details = new LinkedHashMap<>();
        details.put("name", category.getName());
        details.put("description", category.getDescription());
        return new EntityChangeEvent(operation, "CATEGORY", category.getId(), Instant.now(), details);
    }

    public static EntityChangeEvent book(ChangeOperation operation, Book book) {
        Map<String, Object> details = new LinkedHashMap<>();
        details.put("title", book.getTitle());
        details.put("authorName", book.getAuthorName());
        details.put("isbn", book.getIsbn());
        details.put("publishedYear", book.getPublishedYear());
        details.put("categoryId", book.getCategory().getId());
        details.put("categoryName", book.getCategory().getName());
        return new EntityChangeEvent(operation, "BOOK", book.getId(), Instant.now(), details);
    }
}
