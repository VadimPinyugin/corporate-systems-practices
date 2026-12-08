package ru.aks.library.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Название книги обязательно")
    @Size(max = 200, message = "Название не должно превышать 200 символов")
    @Column(nullable = false, length = 200)
    private String title;

    @NotBlank(message = "Автор обязателен")
    @Size(max = 150, message = "Имя автора не должно превышать 150 символов")
    @Column(name = "author_name", nullable = false, length = 150)
    private String authorName;

    @NotBlank(message = "ISBN обязателен")
    @Size(max = 17, message = "ISBN не должен превышать 17 символов")
    @Column(nullable = false, unique = true, length = 17)
    private String isbn;

    @NotNull(message = "Год издания обязателен")
    @Min(value = 1450, message = "Год издания должен быть не ранее 1450")
    @Max(value = 2100, message = "Год издания должен быть не позднее 2100")
    @Column(name = "published_year", nullable = false)
    private Integer publishedYear;

    @NotNull(message = "Категория обязательна")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "category_id", nullable = false)
    private Category category;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthorName() { return authorName; }
    public void setAuthorName(String authorName) { this.authorName = authorName; }
    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public Integer getPublishedYear() { return publishedYear; }
    public void setPublishedYear(Integer publishedYear) { this.publishedYear = publishedYear; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
