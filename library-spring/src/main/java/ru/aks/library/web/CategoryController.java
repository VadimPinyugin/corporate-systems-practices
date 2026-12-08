package ru.aks.library.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.aks.library.entity.Category;
import ru.aks.library.service.CategoryService;

@Controller
public class CategoryController {
    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public String list(Model model) {
        populate(model, new Category());
        return "categories";
    }

    @GetMapping("/categories/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        populate(model, categoryService.findById(id));
        return "categories";
    }

    @PostMapping("/categories")
    public String create(@Valid @ModelAttribute("category") Category category, BindingResult result,
                         Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            populate(model, category);
            return "categories";
        }
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("success", "Категория добавлена");
        return "redirect:/categories";
    }

    @PostMapping("/categories/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("category") Category form,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            form.setName(form.getName());
            populate(model, form);
            return "categories";
        }
        Category category = categoryService.findById(id);
        category.setName(form.getName());
        category.setDescription(form.getDescription());
        categoryService.save(category);
        redirectAttributes.addFlashAttribute("success", "Категория изменена");
        return "redirect:/categories";
    }

    @PostMapping("/categories/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        categoryService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Категория удалена");
        return "redirect:/categories";
    }

    private void populate(Model model, Category category) {
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("category", category);
    }
}
