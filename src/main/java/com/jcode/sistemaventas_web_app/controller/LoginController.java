/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.model.dao.EmployeeDao;
import com.jcode.sistemaventas_web_app.model.dto.Employee;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet(name = "LoginController", urlPatterns = {"/LoginController"})
public class LoginController extends HttpServlet {

    EmployeeDao employeeDao = new EmployeeDao();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");

        if ("login".equalsIgnoreCase(action)) {
            String user = request.getParameter("user");
            String password = request.getParameter("password");

            Employee employee = employeeDao.validate(user, password);

            if (employee != null && employee.getUser() != null && employee.getPassword() != null) {
                // Guardar en sesión
                HttpSession session = request.getSession();
                session.setAttribute("user", employee);

                // Redirigir directamente al HomeController con la acción "menu"
                response.sendRedirect("HomeController?accion=menu");
            } else {
                // Login incorrecto, volver al index
                response.sendRedirect("index.jsp");
            }
        } else {
            response.sendRedirect("index.jsp");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("index.jsp");
    }

    @Override
    public String getServletInfo() {
        return "Controlador de Login";
    }
}

