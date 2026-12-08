package ru.aks.library.web;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpServletRequest;
import ru.aks.library.service.CategoryInUseException;
import ru.aks.library.service.NotFoundException;

@ControllerAdvice(assignableTypes = {CategoryController.class, BookController.class})
public class WebExceptionHandler {
    @ExceptionHandler({CategoryInUseException.class, NotFoundException.class, DataIntegrityViolationException.class})
    public String handleBusinessError(RuntimeException exception, RedirectAttributes redirectAttributes,
                                      HttpServletRequest request) {
        String message = exception instanceof DataIntegrityViolationException
                ? "Нарушено ограничение уникальности или целостности данных"
                : exception.getMessage();
        redirectAttributes.addFlashAttribute("error", message);
        return request.getRequestURI().startsWith("/categories")
                ? "redirect:/categories"
                : "redirect:/books";
    }
}
