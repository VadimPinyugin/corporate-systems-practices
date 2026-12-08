package ru.aks.library.web;

import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.aks.library.entity.Category;
import ru.aks.library.service.CategoryService;

import java.io.IOException;

@WebServlet("/categories")
public class CategoryServlet extends HttpServlet {
    @EJB
    private CategoryService categoryService;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            String editId = request.getParameter("edit");
            if (editId != null) {
                request.setAttribute("category", categoryService.findById(RequestValues.id(request, "edit")));
            }
            request.setAttribute("categories", categoryService.findAll());
            Flash.expose(request);
            request.getRequestDispatcher("/WEB-INF/views/categories.jsp").forward(request, response);
        } catch (RuntimeException exception) {
            Flash.error(request, exception.getMessage());
            response.sendRedirect(request.getContextPath() + "/categories");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            String action = request.getParameter("action");
            if ("create".equals(action)) {
                categoryService.create(
                        RequestValues.required(request, "name", "Название", 100),
                        RequestValues.required(request, "description", "Описание", 500));
                Flash.success(request, "Категория добавлена");
            } else if ("update".equals(action)) {
                categoryService.update(
                        RequestValues.id(request, "id"),
                        RequestValues.required(request, "name", "Название", 100),
                        RequestValues.required(request, "description", "Описание", 500));
                Flash.success(request, "Категория изменена");
            } else if ("delete".equals(action)) {
                categoryService.delete(RequestValues.id(request, "id"));
                Flash.success(request, "Категория удалена");
            } else {
                throw new IllegalArgumentException("Неизвестная операция");
            }
        } catch (RuntimeException exception) {
            Flash.error(request, exception.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/categories");
    }
}
