<%-- 
    Document   : index
    Created on : 24/10/2025, 19:30:15 PM
    Author     : vicedu
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - Sistema</title>

    <!--  Bootstrap 5.3.3 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.13.1/font/bootstrap-icons.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #007bff, #6c63ff);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .card {
            border: none;
            border-radius: 1rem;
            box-shadow: 0 0.75rem 1.5rem rgba(0, 0, 0, 0.15);
        }

        .card img {
            border-radius: 50%;
        }
    </style>
</head>

<body>
    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-5">
                <div class="card p-4 text-center">
                    <div class="card-body">
                        <h3 class="mb-3 fw-bold text-primary">Iniciar Sesión</h3>
                        <img src="img/perfil.png" alt="Logo" width="160" height="160" class="mb-3">
                        <p class="text-muted mb-4">Bienvenidos al Sistema</p>

                        <form action="LoginController" method="POST">
                            <div class="mb-3 text-start">
                                <label for="user" class="form-label">Usuario:</label>
                                <div class="input-group">
                                    <span class="input-group-text"><i class="bi bi-person-fill"></i></span>
                                    <input type="text" id="user" name="user" class="form-control" placeholder="Ingrese su usuario" required>
                                </div>
                            </div>

                            <div class="mb-4 text-start">
                                <label for="password" class="form-label">Contraseña:</label>
                                <div class="input-group">
                                    <span class="input-group-text"><i class="bi bi-lock-fill"></i></span>
                                    <input type="password" id="password" name="password" class="form-control" placeholder="Ingrese su contraseña" required>
                                </div>
                            </div>

                            <button type="submit" name="accion" value="login" class="btn btn-primary w-100">
                                <i class="bi bi-box-arrow-in-right"></i> Ingresar
                            </button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </div>

    <!-- Bootstrap 5 -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>
