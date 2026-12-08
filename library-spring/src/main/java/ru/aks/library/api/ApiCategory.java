package ru.aks.library.api;

import ru.aks.library.entity.Category;

public record ApiCategory(Long id, String name, String description) {
    public static ApiCategory from(Category category) {
        return new ApiCategory(category.getId(), category.getName(), category.getDescription());
    }
}
