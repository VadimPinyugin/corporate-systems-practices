package ru.aks.library.web;

import jakarta.servlet.http.HttpServletRequest;

final class RequestValues {
    private RequestValues() { }

    static String required(HttpServletRequest request, String parameter, String label, int maxLength) {
        String value = request.getParameter(parameter);
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(label + " обязательно");
        }
        value = value.trim();
        if (value.length() > maxLength) {
            throw new IllegalArgumentException(label + " не должно превышать " + maxLength + " символов");
        }
        return value;
    }

    static Long id(HttpServletRequest request, String parameter) {
        try {
            Long value = Long.valueOf(request.getParameter(parameter));
            if (value < 1) {
                throw new NumberFormatException();
            }
            return value;
        } catch (NumberFormatException | NullPointerException exception) {
            throw new IllegalArgumentException("Передан некорректный идентификатор");
        }
    }

    static Integer year(HttpServletRequest request) {
        try {
            Integer year = Integer.valueOf(request.getParameter("publishedYear"));
            if (year < 1450 || year > 2100) {
                throw new NumberFormatException();
            }
            return year;
        } catch (NumberFormatException | NullPointerException exception) {
            throw new IllegalArgumentException("Год издания должен быть в диапазоне от 1450 до 2100");
        }
    }
}
