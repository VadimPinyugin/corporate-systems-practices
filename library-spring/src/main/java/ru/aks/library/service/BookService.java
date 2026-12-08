package ru.aks.library.service;

import ru.aks.library.entity.Book;

import java.util.List;

public interface BookService {
    List<Book> findAll();
    Book findById(Long id);
    Book save(Book book, Long categoryId);
    void delete(Long id);
}
