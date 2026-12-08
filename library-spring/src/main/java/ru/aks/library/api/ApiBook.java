package ru.aks.library.api;

import ru.aks.library.entity.Book;

public record ApiBook(Long id, String title, String authorName, String isbn,
                      Integer publishedYear, Long categoryId, String categoryName) {
    public static ApiBook from(Book book) {
        return new ApiBook(book.getId(), book.getTitle(), book.getAuthorName(), book.getIsbn(),
                book.getPublishedYear(), book.getCategory().getId(), book.getCategory().getName());
    }
}
