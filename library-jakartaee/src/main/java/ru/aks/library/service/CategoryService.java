package ru.aks.library.service;

import ru.aks.library.entity.Category;

import java.util.List;

public interface CategoryService {
    List<Category> findAll();
    Category findById(Long id);
    Category create(String name, String description);
    Category update(Long id, String name, String description);
    void delete(Long id);
}
