package ru.aks.library.web;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

final class Flash {
    private static final String SUCCESS = "flash.success";
    private static final String ERROR = "flash.error";

    private Flash() { }

    static void success(HttpServletRequest request, String message) {
        request.getSession().setAttribute(SUCCESS, message);
    }

    static void error(HttpServletRequest request, String message) {
        request.getSession().setAttribute(ERROR, message);
    }

    static void expose(HttpServletRequest request) {
        HttpSession session = request.getSession(false);
        if (session == null) {
            return;
        }
        request.setAttribute("success", session.getAttribute(SUCCESS));
        request.setAttribute("error", session.getAttribute(ERROR));
        session.removeAttribute(SUCCESS);
        session.removeAttribute(ERROR);
    }
}
