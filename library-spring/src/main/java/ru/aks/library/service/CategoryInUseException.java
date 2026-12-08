package ru.aks.library.service;

public class CategoryInUseException extends RuntimeException {
    public CategoryInUseException() {
        super("Нельзя удалить категорию, пока в ней есть книги");
    }
}
