<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="es">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Bienvenida al Sistema</title>

    <!-- Bootstrap 5.3.3 CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: url('img/Cafe.png') no-repeat center center fixed;
            min-height: 100vh;
            background-size: cover;
            color: white;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .content {
            text-align: center;
            background-color: rgba(0, 0, 0, 0.5); /* Fondo semitransparente */
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 4px 20px rgba(0, 0, 0, 0.3); /* Sombra para destacar */
            width: 80%; /* Ajusta el ancho según lo necesites */
            max-width: 600px; /* Limita el ancho máximo */
        }

        .content img {
            max-width: 300px; /* Limita el tamaño del logo */
            height: auto;
            margin-bottom: 20px; /* Espacio entre el logo y el título */
        }

        .content h1 {
            font-size: 3rem; /* Tamaño del título más grande */
            font-weight: bold;
        }

        .content p {
            font-size: 1.25rem;
        }

        .content .btn {
            font-size: 1rem;
        }
    </style>
</head>

<body>
    <!-- Contenido principal centrado con fondo semitransparente -->
    <div class="content">
        <!-- Logo arriba del título -->
        <img src="img/logo.png" alt="Logo Coffee Testing">

        <!-- Título y texto -->
        <h1 class="display-5">Bienvenido al Sistema</h1>
        <p class="lead">Coffee Testing</p>
        <a href="#" class="btn btn-primary">
            <i class="bi bi-house-door"></i> Ir al inicio
        </a>
    </div>

    <!-- Bootstrap 5 JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>
