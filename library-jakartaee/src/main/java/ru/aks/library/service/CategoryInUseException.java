package ru.aks.library.service;

import jakarta.ejb.ApplicationException;

@ApplicationException(rollback = true)
public class CategoryInUseException extends RuntimeException {
    public CategoryInUseException() {
        super("Нельзя удалить категорию, пока в ней есть книги");
    }
}
