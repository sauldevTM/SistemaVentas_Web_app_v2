/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.model.dto.Employee;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "HomeController", urlPatterns = {"/HomeController"})
public class HomeController extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            // No hay sesión, volver al login
            response.sendRedirect("index.jsp");
            return;
        }

        Employee employee = (Employee) session.getAttribute("user");
        request.setAttribute("employee", employee); // ✅ Para mostrar nombre en main.jsp si quieres

        String action = request.getParameter("accion");

        if ("menu".equalsIgnoreCase(action) || action == null) {
            request.getRequestDispatcher("main.jsp").forward(request, response); 
        } else if ("home".equalsIgnoreCase(action)) {
            request.getRequestDispatcher("home.jsp").forward(request, response);
        } else {
            // Acción por defecto
            request.getRequestDispatcher("main.jsp").forward(request, response); 
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    @Override
    public String getServletInfo() {
        return "Controlador de Home";
    }
}

