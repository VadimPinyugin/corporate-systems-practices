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
import ru.aks.library.entity.Book;
import ru.aks.library.service.BookService;
import ru.aks.library.service.CategoryService;

@Controller
public class BookController {
    private final BookService bookService;
    private final CategoryService categoryService;

    public BookController(BookService bookService, CategoryService categoryService) {
        this.bookService = bookService;
        this.categoryService = categoryService;
    }

    @GetMapping("/books")
    public String list(Model model) {
        populate(model, new BookForm());
        return "books";
    }

    @GetMapping("/books/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        populate(model, BookForm.from(bookService.findById(id)));
        return "books";
    }

    @PostMapping("/books")
    public String create(@Valid @ModelAttribute("book") BookForm form, BindingResult result,
                         Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            populate(model, form);
            return "books";
        }
        bookService.save(form.toBook(new Book()), form.getCategoryId());
        redirectAttributes.addFlashAttribute("success", "Книга добавлена");
        return "redirect:/books";
    }

    @PostMapping("/books/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("book") BookForm form,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            form.setId(id);
            populate(model, form);
            return "books";
        }
        bookService.save(form.toBook(bookService.findById(id)), form.getCategoryId());
        redirectAttributes.addFlashAttribute("success", "Книга изменена");
        return "redirect:/books";
    }

    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        bookService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Книга удалена");
        return "redirect:/books";
    }

    private void populate(Model model, BookForm book) {
        model.addAttribute("books", bookService.findAll());
        model.addAttribute("categories", categoryService.findAll());
        model.addAttribute("book", book);
    }
}
