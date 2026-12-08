package ru.aks.library.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import ru.aks.library.entity.Category;

public record CategoryPayload(
        @NotBlank(message = "Название категории обязательно")
        @Size(max = 100, message = "Название не должно превышать 100 символов") String name,
        @NotBlank(message = "Описание категории обязательно")
        @Size(max = 500, message = "Описание не должно превышать 500 символов") String description) {
    public Category applyTo(Category category) {
        category.setName(name);
        category.setDescription(description);
        return category;
    }
}
