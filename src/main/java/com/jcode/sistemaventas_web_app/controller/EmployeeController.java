/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.model.dao.EmployeeDao;
import com.jcode.sistemaventas_web_app.model.dto.Employee;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controlador para la gestión de empleados.
 * Maneja las operaciones CRUD sobre la entidad Employee.
 * 
 * @author vicedu
 */
@WebServlet(name = "EmployeeController", urlPatterns = {"/EmployeeController"})
public class EmployeeController extends HttpServlet {

    private Employee employee = new Employee();
    private EmployeeDao employeeDao = new EmployeeDao();
    private int id;

    /**
     * Procesa las solicitudes HTTP GET y POST.
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        String menu = request.getParameter("menu");

        if ("employee".equalsIgnoreCase(menu)) {

            switch (action) {

                case "list":
                    List<Employee> list = employeeDao.listAll();
                    request.setAttribute("listEmployee", list);
                    break;

                case "agregar":
                    employee.setDni(Long.valueOf(request.getParameter("dni")));
                    employee.setName(request.getParameter("name"));
                    employee.setPhone(request.getParameter("phone"));
                    employee.setState(request.getParameter("state"));
                    employee.setUser(request.getParameter("user"));
                    employee.setPassword(request.getParameter("password"));
                    employeeDao.add(employee);

                    // Redirigir para evitar reenvío del formulario
                    response.sendRedirect("EmployeeController?menu=employee&accion=list");
                    return;

                case "editar":
                    id = Integer.parseInt(request.getParameter("id"));
                    Employee emp = employeeDao.listById(id);
                    request.setAttribute("employee", emp);
                    List<Employee> listEdit = employeeDao.listAll();
                    request.setAttribute("listEmployee", listEdit);
                    request.getRequestDispatcher("employee.jsp").forward(request, response);
                    return;

                case "actualizar":
                    employee.setDni(Long.valueOf(request.getParameter("dni")));
                    employee.setName(request.getParameter("name"));
                    employee.setPhone(request.getParameter("phone"));
                    employee.setState(request.getParameter("state"));
                    employee.setUser(request.getParameter("user"));
                    employee.setPassword(request.getParameter("password"));
                    employee.setId_employee(id);
                    employeeDao.update(employee);

                    response.sendRedirect("EmployeeController?menu=employee&accion=list");
                    return;

                case "eliminar":
                    employeeDao.delete(Integer.parseInt(request.getParameter("id")));
                    response.sendRedirect("EmployeeController?menu=employee&accion=list");
                    return;

                default:
                    request.setAttribute("error", "Acción no válida");
                    break;
            }

            // Mostrar la vista principal con la lista de empleados
            List<Employee> listFinal = employeeDao.listAll();
            request.setAttribute("listEmployee", listFinal);
            request.getRequestDispatcher("employee.jsp").forward(request, response);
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
        return "Controlador de empleados";
    }
}
