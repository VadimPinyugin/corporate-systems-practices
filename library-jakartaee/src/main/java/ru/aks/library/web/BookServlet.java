package ru.aks.library.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.aks.library.service.BookService;
import ru.aks.library.service.CategoryService;

import java.io.IOException;

@WebServlet("/books")
public class BookServlet extends HttpServlet {
    @EJB
    private BookService bookService;

    @EJB
    private CategoryService categoryService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String editId = request.getParameter("edit");
            if (editId != null) {
                request.setAttribute("book", bookService.findById(RequestValues.id(request, "edit")));
            }
            request.setAttribute("books", bookService.findAll());
            request.setAttribute("categories", categoryService.findAll());
            Flash.expose(request);
            request.getRequestDispatcher("/WEB-INF/views/books.jsp").forward(request, response);
        } catch (RuntimeException exception) {
            Flash.error(request, exception.getMessage());
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String action = request.getParameter("action");
            if ("delete".equals(action)) {
                bookService.delete(RequestValues.id(request, "id"));
                Flash.success(request, "Книга удалена");
                response.sendRedirect(request.getContextPath() + "/books");
                return;
            }
            String title = RequestValues.required(request, "title", "Название", 200);
            String authorName = RequestValues.required(request, "authorName", "Автор", 150);
            String isbn = RequestValues.required(request, "isbn", "ISBN", 17);
            Integer publishedYear = RequestValues.year(request);
            Long categoryId = RequestValues.id(request, "categoryId");
            if ("create".equals(action)) {
                bookService.create(title, authorName, isbn, publishedYear, categoryId);
                Flash.success(request, "Книга добавлена");
            } else if ("update".equals(action)) {
                bookService.update(RequestValues.id(request, "id"), title, authorName, isbn, publishedYear, categoryId);
                Flash.success(request, "Книга изменена");
            } else {
                throw new IllegalArgumentException("Неизвестная операция");
            }
        } catch (RuntimeException exception) {
            Flash.error(request, exception.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/books");
    }
}
