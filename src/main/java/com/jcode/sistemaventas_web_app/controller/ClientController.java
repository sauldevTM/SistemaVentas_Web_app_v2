/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.model.dao.ClientDao;
import com.jcode.sistemaventas_web_app.model.dto.Client;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ClientController", urlPatterns = {"/ClientController"})
public class ClientController extends HttpServlet {

    private final ClientDao clientDao = new ClientDao();

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        String menu = request.getParameter("menu");

        if (menu != null && menu.equalsIgnoreCase("client")) {

            switch (action) {

                case "list":
                    // Listar todos o por filtro
                    String text = request.getParameter("text");
                    if (text == null) text = "";
                    List<Client> list = clientDao.listAll(text);
                    request.setAttribute("listClient", list);
                    request.setAttribute("client", new Client()); // formulario vacío
                    request.getRequestDispatcher("client.jsp").forward(request, response);
                    break;

                case "agregar":
                    // Agregar nuevo cliente
                    Client clientAdd = new Client();
                    clientAdd.setDni(request.getParameter("dni"));
                    clientAdd.setName(request.getParameter("name"));
                    clientAdd.setAddress(request.getParameter("address"));
                    clientAdd.setState(request.getParameter("state"));
                    clientDao.add(clientAdd);

                    response.sendRedirect("ClientController?menu=client&accion=list");
                    break;

                case "editar":
                    // Preparar datos para editar en el mismo JSP
                    int idEditar = Integer.parseInt(request.getParameter("id"));
                    Client clientEdit = clientDao.listById(idEditar);
                    request.setAttribute("client", clientEdit);

                    // Mantener la lista de clientes para mostrar en la tabla
                    List<Client> listEdit = clientDao.listAll("");
                    request.setAttribute("listClient", listEdit);

                    request.getRequestDispatcher("client.jsp").forward(request, response);
                    break;

                case "actualizar":
                    // Actualizar cliente
                    int idActualizar = Integer.parseInt(request.getParameter("id"));
                    Client clientUpdate = new Client();
                    clientUpdate.setId_Client(idActualizar);
                    clientUpdate.setDni(request.getParameter("dni"));
                    clientUpdate.setName(request.getParameter("name"));
                    clientUpdate.setAddress(request.getParameter("address"));
                    clientUpdate.setState(request.getParameter("state"));
                    clientDao.update(clientUpdate);

                    response.sendRedirect("ClientController?menu=client&accion=list");
                    break;

                case "eliminar":
                    // Eliminar cliente
                    int idEliminar = Integer.parseInt(request.getParameter("id"));
                    clientDao.delete(idEliminar);
                    response.sendRedirect("ClientController?menu=client&accion=list");
                    break;

                case "buscar":
                    // Buscar cliente por DNI o nombre
                    String dniBuscar = request.getParameter("text");
                    List<Client> resultados = clientDao.listAll(dniBuscar);
                    request.setAttribute("listClient", resultados);
                    request.setAttribute("client", new Client()); // formulario vacío
                    request.getRequestDispatcher("client.jsp").forward(request, response);
                    break;

                default:
                    response.sendRedirect("ClientController?menu=client&accion=list");
                    break;
            }

        } else {
            response.sendRedirect("index.jsp");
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
        return "Controlador de Clientes";
    }
}

