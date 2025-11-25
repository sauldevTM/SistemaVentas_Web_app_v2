<%-- 
    Document   : Product
    Created on : 24/10/2025, 19:30:15 PM
    Author     : vicedu
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de Productos</title>

    <!-- Bootstrap 5.3 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css">
</head>

<body class="bg-light">
    <div class="container-fluid py-4">
        <div class="row g-4">
            <!-- Formulario de producto -->
            <div class="col-lg-4">
                <div class="card shadow-sm">
                    <div class="card-header bg-primary text-white">
                        <i class="bi bi-box-seam"></i> Producto
                    </div>
                    <div class="card-body">
                        <form action="ProductController?menu=product" method="POST">
                            <div class="mb-3">
                                <label class="form-label">Nombre:</label>
                                <input type="text" value="${product.name}" name="name" class="form-control">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Precio:</label>
                                <input type="text" value="${product.price}" name="price" class="form-control">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Stock:</label>
                                <input type="text" value="${product.stock}" name="stock" class="form-control">
                            </div>
                            <div class="mb-3">
                                <label class="form-label">Estado:</label>
                                <input type="text" value="${product.state}" name="state" class="form-control">
                            </div>
                            <div class="d-flex justify-content-between">
                                <button type="submit" name="accion" value="agregar" class="btn btn-info text-dark">
                                    <i class="bi bi-plus-circle"></i> Agregar
                                </button>
                                <button type="submit" name="accion" value="actualizar" class="btn btn-success text-dark">
                                    <i class="bi bi-pencil-square"></i> Actualizar
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

            <!-- Tabla de productos -->
            <div class="col-lg-8">
                <!-- Buscador -->
                <form action="ProductController?menu=product" method="POST" class="d-flex mb-3">
                    <input type="search" name="text" value="${textoBuscado}" class="form-control me-2"
                           placeholder="Buscar producto por nombre o código...">
                    <button type="submit" name="accion" value="list" class="btn btn-outline-dark">
                        <i class="bi bi-search" style="color:black;"></i>
                    </button>
                </form>

                <!-- Tabla de resultados -->
                <div class="table-responsive shadow-sm bg-white rounded">
                    <table class="table table-hover align-middle mb-0">
                        <thead class="table-dark">
                            <tr>
                                <th>ID</th>
                                <th>Nombre</th>
                                <th>Precio</th>
                                <th>Stock</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="product" items="${listproduct}">
                                <tr>
                                    <td>${product.id_Product}</td>
                                    <td>${product.name}</td>
                                    <td>${product.price}</td>
                                    <td>${product.stock}</td>
                                    <td>${product.state}</td>
                                    <td>
                                        <!-- Botón editar -->
                                        <form action="ProductController?menu=product" method="POST" class="d-inline">
                                            <input type="hidden" name="id" value="${product.id_Product}">
                                            <button type="submit" name="accion" value="editar"
                                                    class="btn btn-warning btn-sm text-dark">
                                                <i class="bi bi-pencil"></i>
                                            </button>
                                        </form>
                                        <!-- Botón eliminar -->
                                        <form action="ProductController?menu=product" method="POST" class="d-inline">
                                            <input type="hidden" name="id" value="${product.id_Product}">
                                            <button type="submit" name="accion" value="eliminar"
                                                    class="btn btn-danger btn-sm text-light"
                                                    onclick="return confirm('¿Eliminar este producto?');">
                                                <i class="bi bi-trash"></i>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                            </c:forEach>

                            <!-- Si no hay productos -->
                            <c:if test="${empty listproduct}">
                                <tr>
                                    <td colspan="6" class="text-center text-muted">No se encontraron productos.</td>
                                </tr>
                            </c:if>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap 5 JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
