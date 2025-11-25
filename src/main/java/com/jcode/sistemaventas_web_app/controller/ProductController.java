/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.jcode.sistemaventas_web_app.controller;

import com.jcode.sistemaventas_web_app.model.dao.ProductDao;
import com.jcode.sistemaventas_web_app.model.dto.Product;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "ProductController", urlPatterns = {"/ProductController"})
public class ProductController extends HttpServlet {

    Product product = new Product();
    ProductDao productDao = new ProductDao();
    int id;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("accion");
        String menu = request.getParameter("menu");

        if (menu.equalsIgnoreCase("product")) {
            String text = request.getParameter("text");
            if (text == null) text = "";

            switch (action) {
                case "list":
                    // Búsqueda con filtro
                    List<Product> list = productDao.listAll(text);
                    request.setAttribute("listproduct", list);
                    request.setAttribute("textoBuscado", text);
                    break;

                case "agregar":
                    product.setName(request.getParameter("name"));
                    product.setPrice(Float.valueOf(request.getParameter("price")));
                    product.setStock(Integer.parseInt(request.getParameter("stock")));
                    product.setState(request.getParameter("state"));
                    productDao.add(product);
                    // Luego de agregar, listar todos
                    request.setAttribute("listproduct", productDao.listAll(""));
                    break;

                case "editar":
                    id = Integer.parseInt(request.getParameter("id"));
                    Product _product = productDao.listById(id);
                    request.setAttribute("product", _product);
                    request.setAttribute("listproduct", productDao.listAll(""));
                    break;

                case "actualizar":
                    product.setName(request.getParameter("name"));
                    product.setPrice(Float.valueOf(request.getParameter("price")));
                    product.setStock(Integer.parseInt(request.getParameter("stock")));
                    product.setState(request.getParameter("state"));
                    product.setId_Product(id);
                    productDao.update(product);
                    request.setAttribute("listproduct", productDao.listAll(""));
                    break;

                case "eliminar":
                    productDao.delete(Integer.parseInt(request.getParameter("id")));
                    request.setAttribute("listproduct", productDao.listAll(""));
                    break;

                default:
                    // Si no hay acción, listar todos
                    request.setAttribute("listproduct", productDao.listAll(""));
                    break;
            }

            // Mantiene el texto buscado en el campo
            request.setAttribute("textoBuscado", text);

            // Reenvía una sola vez al JSP
            request.getRequestDispatcher("product.jsp").forward(request, response);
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
        return "ProductController para CRUD y búsqueda de productos";
    }

}


