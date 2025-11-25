<%-- 
    Document   : Client
    Created on : 24/10/2025, 19:30:15 PM
    Author     : vicedu
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestión de Clientes</title>

    <!-- Bootstrap -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.css" rel="stylesheet">

    <style>
        body { background-color: #f8f9fa; }
        .card { border-radius: 10px; box-shadow: 0px 2px 10px rgba(0,0,0,0.1); }
        .table th { background-color: #0d6efd; color: white; }
        .btn i { margin-right: 4px; }
        .form-control { border-radius: 6px; }
    </style>
</head>

<body>
<div class="container-fluid mt-4">
    <div class="row g-4">

        <!-- FORMULARIO CLIENTE -->
        <div class="col-md-4">
            <div class="card">
                <div class="card-header bg-primary text-white">
                    <i class="bi bi-person-fill"></i> Registro de Cliente
                </div>
                <div class="card-body">
                    <form action="ClientController?menu=client" method="POST">
                        <input type="hidden" name="id" value="${client.id_Client}">

                        <div class="mb-3">
                            <label class="form-label fw-bold">No. DNI:</label>
                            <input type="text" name="dni" value="${client.dni}" class="form-control"
                                   placeholder="Ingrese DNI" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Nombre:</label>
                            <input type="text" name="name" value="${client.name}" class="form-control"
                                   placeholder="Nombre completo" required>
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Dirección:</label>
                            <input type="text" name="address" value="${client.address}" class="form-control"
                                   placeholder="Dirección del cliente">
                        </div>

                        <div class="mb-3">
                            <label class="form-label fw-bold">Estado:</label>
                            <input type="text" name="state" value="${client.state}" class="form-control"
                                   placeholder="Activo / Inactivo">
                        </div>

                        <div class="d-flex justify-content-between">
                            <button type="submit" name="accion" value="agregar" class="btn btn-primary">
                                <i class="bi bi-person-plus-fill"></i> Agregar
                            </button>
                            <button type="submit" name="accion" value="actualizar" class="btn btn-success">
                                <i class="bi bi-pencil-square"></i> Actualizar
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <!-- TABLA DE CLIENTES -->
        <div class="col-md-8">
            <div class="card">
                <div class="card-header bg-secondary text-white d-flex justify-content-between align-items-center">
                    <span><i class="bi bi-people-fill"></i> Lista de Clientes</span>

                    <!-- FORMULARIO DE BÚSQUEDA -->
                    <form action="ClientController?menu=client" method="POST" class="d-flex">
                        <input type="search" name="text" class="form-control me-2" placeholder="Buscar cliente...">
                        <button type="submit" name="accion" value="buscar" class="btn btn-light">
                            <i class="bi bi-search"></i>
                        </button>
                    </form>
                </div>

                <div class="card-body">
                    <div class="table-responsive">
                        <table class="table table-bordered table-hover align-middle text-center">
                            <thead>
                            <tr>
                                <th>ID</th>
                                <th>No. DNI</th>
                                <th>Nombre</th>
                                <th>Dirección</th>
                                <th>Estado</th>
                                <th>Acciones</th>
                            </tr>
                            </thead>
                            <tbody>
                            <c:choose>
                                <c:when test="${not empty listClient}">
                                    <c:forEach var="c" items="${listClient}">
                                        <tr>
                                            <td>${c.id_Client}</td>
                                            <td>${c.dni}</td>
                                            <td>${c.name}</td>
                                            <td>${c.address}</td>
                                            <td>${c.state}</td>
                                            <td>
                                                <form action="ClientController?menu=client" method="POST" class="d-inline">
                                                    <input type="hidden" name="id" value="${c.id_Client}">
                                                    <button type="submit" name="accion" value="editar"
                                                            class="btn btn-warning btn-sm me-1" title="Editar">
                                                        <i class="bi bi-pencil-fill text-dark"></i>
                                                    </button>
                                                    <button type="submit" name="accion" value="eliminar"
                                                            class="btn btn-danger btn-sm" title="Eliminar"
                                                            onclick="return confirm('¿Seguro que deseas eliminar este cliente?');">
                                                        <i class="bi bi-trash-fill text-light"></i>
                                                    </button>
                                                </form>
                                            </td>
                                        </tr>
                                    </c:forEach>
                                </c:when>
                                <c:otherwise>
                                    <tr>
                                        <td colspan="6" class="text-center">No hay clientes registrados.</td>
                                    </tr>
                                </c:otherwise>
                            </c:choose>
                            </tbody>
                        </table>
                    </div>
                </div>

            </div>
        </div>

    </div>
</div>

<!-- Bootstrap JS -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
