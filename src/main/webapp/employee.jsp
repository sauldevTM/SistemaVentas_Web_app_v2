<%-- 
    Document   : Employee
    Created on : 24/10/2025, 19:30:15 PM
    Author     : vicedu
--%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Bootstrap 5.3.3 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet">

    <title>Gestión de Empleados</title>
</head>

<body>
    <div class="d-flex flex-wrap">
        <!-- FORMULARIO -->
        <div class="card col-sm-4 m-2 shadow-sm">
            <div class="card-body">
                <h5 class="card-title text-center mb-3">Formulario Empleado</h5>

                <form action="EmployeeController?menu=employee" method="POST">
                    <div class="mb-3">
                        <label class="form-label">DNI:</label>
                        <input type="text" value="${employee.dni}" name="dni" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Nombre:</label>
                        <input type="text" value="${employee.name}" name="name" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Teléfono:</label>
                        <input type="text" value="${employee.phone}" name="phone" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Estado:</label>
                        <input type="text" value="${employee.state}" name="state" class="form-control">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Usuario:</label>
                        <input type="text" value="${employee.user}" name="user" class="form-control" required>
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Contraseña:</label>
                        <input type="password" name="password" class="form-control" value="${employee.password}">
                    </div>
                    <div class="mb-3">
                        <label class="form-label">Repita la contraseña:</label>
                        <input type="password" name="pass" class="form-control">
                    </div>

                    <div class="d-flex justify-content-between">
                        <button type="submit" name="accion" value="agregar" class="btn btn-info text-dark">
                            <i class="bi bi-person-plus"></i> Agregar
                        </button>
                        <button type="submit" name="accion" value="actualizar" class="btn btn-success text-dark">
                            <i class="bi bi-person-gear"></i> Actualizar
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <!-- TABLA -->
        <div class="col-sm-7 m-2">
            <h5 class="mb-3 text-center">Lista de Empleados</h5>
            <table class="table table-striped table-hover align-middle">
                <thead class="table-dark text-center">
                    <tr>
                        <th>ID</th>
                        <th>DNI</th>
                        <th>Nombre</th>
                        <th>Teléfono</th>
                        <th>Estado</th>
                        <th>Usuario</th>
                        <th>Acciones</th>
                    </tr>
                </thead>
                <tbody class="text-center">
                    <c:forEach var="item" items="${listEmployee}">
                        <tr>
                            <td>${item.id_employee}</td>
                            <td>${item.dni}</td>
                            <td>${item.name}</td>
                            <td>${item.phone}</td>
                            <td>${item.state}</td>
                            <td>${item.user}</td>
                            <td>
                                <form action="EmployeeController?menu=employee" method="POST" class="d-inline">
                                    <input type="hidden" name="id" value="${item.id_employee}">
                                    <button type="submit" name="accion" value="editar" class="btn btn-warning btn-sm text-dark">
                                        <i class="bi bi-pencil-square"></i>
                                    </button>
                                    <button type="submit" name="accion" value="eliminar" class="btn btn-danger btn-sm text-dark"
                                        onclick="return confirm('¿Seguro que deseas eliminar este empleado?');">
                                        <i class="bi bi-trash3"></i>
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>
    </div>

    <!-- Bootstrap 5  -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>

