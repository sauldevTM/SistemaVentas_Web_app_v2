<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Panel Principal - Sistema de Ventas</title>

    <!-- Bootstrap 5 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <!-- Bootstrap Icons -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css">

    <style>
        body {
            background-color: #DDDDDD;
        }

        /* Navbar */
        .navbar-nav .nav-item .btn {
            margin-left: 8px;
            border-radius: 8px;
        }

        /* Iframe */
        #content-frame {
            width: 100%;
            height: calc(100vh - 160px); /* Ajusta según navbar + footer */
            border: none;
            border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
        }

        /* Footer */
        footer {
            background-color: #343a40;
            color: #f8f9fa;
            padding: 1rem 0;
            position: absolute;
            bottom: 0;
            width: 100%;
            font-size: 0.875rem;
        }

        /* Dropdown usuario */
        .dropdown-menu img {
            border-radius: 50%;
            margin-bottom: 0.5rem;
        }

        .dropdown-item:hover {
            background-color: #f1f1f1;
        }

        /* Botones navbar hover */
        .navbar-dark .btn-outline-light:hover {
            background-color: #495057;
            color: #fff;
        }
    </style>
</head>

<body>
    <!-- Navbar -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark shadow-sm">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold" href="#">Coffee Testing</a>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav"
                aria-controls="navbarNav" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarNav">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <li class="nav-item">
                        <a class="btn btn-outline-light" href="HomeController?accion=home" target="myframe">
                            <i class="bi bi-house-door"></i> Home
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-outline-light" href="ProductController?menu=product&accion=list" target="myframe">
                            <i class="bi bi-briefcase"></i> Producto
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-outline-light" href="EmployeeController?menu=employee&accion=list" target="myframe">
                            <i class="bi bi-people"></i> Empleado
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-outline-light" href="ClientController?menu=client&accion=list" target="myframe">
                            <i class="bi bi-person-lines-fill"></i> Clientes
                        </a>
                    </li>
                    <li class="nav-item">
                        <a class="btn btn-outline-light" href="SaleController?menu=sale&accion=default" target="myframe">
                            <i class="bi bi-receipt-cutoff"></i> Nueva Venta
                        </a>
                    </li>
                </ul>

                <!-- Dropdown usuario -->
                <div class="dropdown">
                    <button class="btn btn-outline-light dropdown-toggle" type="button" id="userDropdown"
                        data-bs-toggle="dropdown" aria-expanded="false">
                        <i class="bi bi-person-circle"></i> ${user.getName()}
                    </button>
                    <ul class="dropdown-menu dropdown-menu-end" aria-labelledby="userDropdown">
                        <li class="text-center mt-2">
                            <img src="img/perfil.png" alt="Perfil" width="60">
                        </li>
                        <li><hr class="dropdown-divider"></li>
                        <li><a class="dropdown-item" href="#">${user.getUser()}</a></li>
                        <li><a class="dropdown-item" href="#">user@gmail.com</a></li>
                        <li><hr class="dropdown-divider"></li>
                        <li>
                            <form action="LoginController" method="POST" class="m-0">
                                <button name="accion" value="exit" class="dropdown-item text-danger">
                                    <i class="bi bi-box-arrow-right"></i> Salir
                                </button>
                            </form>
                        </li>
                    </ul>
                </div>
            </div>
        </div>
    </nav>

    <!-- Contenido principal -->
    <div class="container my-4">
        <iframe id="content-frame" name="myframe" src="HomeController?accion=home"></iframe>
    </div>

    <!-- Footer -->
    <footer>
        <div class="container text-center">
            &copy; 2025 Sistema de Ventas - Coffee Testing S.A. | Todos los derechos reservados
        </div>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
