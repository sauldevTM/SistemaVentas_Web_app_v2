<%-- 
    Document   : Sale
    Created on : 24/10/2025, 19:30:15 PM
    Author     : vicedu
--%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <title>Nueva Venta</title>

    <!-- Bootstrap 5.3.3 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet">

    <style>
        @media print {
            .parte1, .btn, .accion {
                display: none;
            }
        }
        body {
            background-color: #f8f9fa;
        }
        .card {
            border-radius: 10px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        .table th {
            background-color: #0d6efd;
            color: white;
        }
        .btn i {
            margin-right: 4px;
        }
    </style>
</head>

<body>
<div class="container-fluid mt-3">
    <div class="row g-4">

        <!-- PANEL CLIENTE Y PRODUCTO -->
        <div class="col-md-5 parte1">
            <div class="card shadow-sm">
                <form action="SaleController?menu=sale" method="POST">
                    <div class="card-body">
                        <h6 class="fw-bold mb-3"><i class="bi bi-person-circle"></i> Datos Cliente</h6>
                        <div class="row g-2 mb-3">
                            <div class="col-md-6 d-flex">
                                <input type="text" name="clientDni" value="${client.dni}" class="form-control" placeholder="No. Dni">
                                <button type="submit" name="accion" value="searchClient" class="btn btn-outline-info ms-2" title="Buscar cliente">
                                    <i class="bi bi-search"></i>
                                </button>
                            </div>
                            <div class="col-md-6">
                                <input type="text" name="clientName" value="${client.name}" class="form-control" placeholder="Nombre Cliente" readonly>
                            </div>
                        </div>

                        <h6 class="fw-bold mb-3"><i class="bi bi-box-seam"></i> Datos Producto</h6>
                        <div class="row g-2 mb-3">
                            <div class="col-md-6 d-flex">
                                <input type="text" name="productCode" value="${product.id_Product}" class="form-control" placeholder="Código">
                                <button type="submit" name="accion" value="searchProduct" class="btn btn-outline-info ms-2" title="Buscar producto">
                                    <i class="bi bi-search"></i>
                                </button>
                            </div>
                            <div class="col-md-6">
                                <input type="text" name="productName" value="${product.name}" class="form-control" placeholder="Descripción" readonly>
                            </div>
                        </div>

                        <div class="row g-2 mb-3">
                            <div class="col-md-6">
                                <input type="text" name="price" value="${product.price}" class="form-control" placeholder="$/.0.00" readonly>
                            </div>
                            <div class="col-md-3">
                                <input type="number" name="Quantity" value="1" class="form-control" min="1" placeholder="Cantidad">
                            </div>
                            <div class="col-md-3">
                                <input type="text" name="stock" value="${product.stock}" class="form-control" placeholder="Stock" readonly>
                            </div>
                        </div>

                        <div class="mb-3">
                            <button type="submit" name="accion" value="agregar" class="btn btn-primary w-100">
                                <i class="bi bi-cart-plus"></i> Agregar
                            </button>
                        </div>
                    </div>
                </form>
            </div>
        </div>

        <!-- PANEL DETALLE DE VENTA -->
        <div class="col-md-7">
            <div class="card shadow-sm">
                <div class="card-body">
                    <div class="row g-2 mb-3 justify-content-end">
                        <div class="col-md-6 d-flex align-items-center">
                            <label for="noSerie" class="form-label me-2 fw-bold">No. Serie:</label>
                            <input type="text" id="noSerie" name="noSerie" value="${NoSerie}" class="form-control" readonly>
                        </div>
                    </div>

                    <div class="table-responsive">
                        <table class="table table-hover table-bordered align-middle text-center">
                            <thead>
                                <tr>
                                    <th>Id</th>
                                    <th>Código</th>
                                    <th>Descripción</th>
                                    <th>Precio</th>
                                    <th>Cantidad</th>
                                    <th>Subtotal</th>
                                    <th class="accion">Acciones</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="sale" items="${listSale}">
                                    <tr>
                                        <td>${sale.item}</td>
                                        <td>${sale.product.id_Product}</td>
                                        <td>${sale.product.name}</td>
                                        <td>${sale.product.price}</td>
                                        <td>${sale.quantity}</td>
                                        <td>${sale.subTotal}</td>
                                        <td class="accion">
                                            <form action="SaleController?menu=sale" method="POST" style="display:inline;">
                                                <input type="hidden" name="item" value="${sale.item}">
                                                <button type="submit" name="accion" value="editar" class="btn btn-warning btn-sm text-dark" title="Editar">
                                                    <i class="bi bi-pencil-square"></i>
                                                </button>
                                            </form>
                                            <form action="SaleController?menu=sale" method="POST" style="display:inline;">
                                                <input type="hidden" name="item" value="${sale.item}">
                                                <button type="submit" name="accion" value="eliminar" class="btn btn-danger btn-sm text-dark" title="Eliminar">
                                                    <i class="bi bi-trash3"></i>
                                                </button>
                                            </form>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>

                    <div class="row g-2 mt-3 align-items-center">
                        <div class="col-md-6 d-flex">
                            <form action="SaleController?menu=sale" method="POST" class="d-flex gap-2">
                                <button type="submit" name="accion" value="addSale" class="btn btn-success">
                                    <i class="bi bi-check-circle"></i> Generar Venta
                                </button>
                                <button type="submit" name="accion" value="cancelar" class="btn btn-danger">
                                    <i class="bi bi-x-circle"></i> Cancelar
                                </button>
                            </form>
                        </div>
                        <div class="col-md-4 ms-auto">
                            <input type="text" name="total" value="S/. ${total}" class="form-control text-center fw-bold" readonly>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</div>

<!-- Bootstrap 5 -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

