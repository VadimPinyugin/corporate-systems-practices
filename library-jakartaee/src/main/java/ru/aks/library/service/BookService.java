package ru.aks.library.service;

import ru.aks.library.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    Book findById(Long id);
    Book create(String title, String authorName, String isbn, Integer publishedYear, Long categoryId);
    Book update(Long id, String title, String authorName, String isbn, Integer publishedYear, Long categoryId);
    void delete(Long id);
}
