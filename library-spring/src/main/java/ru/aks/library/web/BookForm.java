package ru.aks.library.web;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import ru.aks.library.entity.Book;

public class BookForm {
    private Long id;

    @NotBlank(message = "Название книги обязательно")
    @Size(max = 200, message = "Название не должно превышать 200 символов")
    private String title;

    @NotBlank(message = "Автор обязателен")
    @Size(max = 150, message = "Имя автора не должно превышать 150 символов")
    private String authorName;

    @NotBlank(message = "ISBN обязателен")
    @Size(max = 17, message = "ISBN не должен превышать 17 символов")
    private String isbn;

    @NotNull(message = "Год издания обязателен")
    @Min(value = 1450, message = "Год издания должен быть не ранее 1450")
    @Max(value = 2100, message = "Год издания должен быть не позднее 2100")
    private Integer publishedYear;

    @NotNull(message = "Категория обязательна")
    private Long categoryId;

    public static BookForm from(Book book) {
        BookForm form = new BookForm();
        form.id = book.getId();
        form.title = book.getTitle();
        form.authorName = book.getAuthorName();
        form.isbn = book.getIsbn();
        form.publishedYear = book.getPublishedYear();
        form.categoryId = book.getCategory().getId();
        return form;
    }

    public Book toBook(Book target) {
        target.setTitle(title);
        target.setAuthorName(authorName);
        target.setIsbn(isbn);
        target.setPublishedYear(publishedYear);
        return target;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getPublishedYear() { return publishedYear; }
    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }
    public Long getCategoryId() { return categoryId; }
    public void setCategoryId(Long categoryId) { this.categoryId = categoryId; }
}
