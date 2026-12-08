package ru.aks.library.api;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.aks.library.entity.Book;

public record BookPayload(
        @NotBlank(message = "Название книги обязательно")
        @Size(max = 200, message = "Название не должно превышать 200 символов") String title,
        @NotBlank(message = "Автор обязателен")
        @Size(max = 150, message = "Имя автора не должно превышать 150 символов") String authorName,
        @NotBlank(message = "ISBN обязателен")
        @Size(max = 17, message = "ISBN не должен превышать 17 символов") String isbn,
        @NotNull(message = "Год издания обязателен")
        @Min(value = 1450, message = "Год издания должен быть не ранее 1450")
        @Max(value = 2100, message = "Год издания должен быть не позднее 2100") Integer publishedYear,
        @NotNull(message = "Категория обязательна") Long categoryId) {
    public Book applyTo(Book book) {
        book.setTitle(title);
        book.setAuthorName(authorName);
        book.setIsbn(isbn);
        book.setPublishedYear(publishedYear);
        return book;
    }
}
