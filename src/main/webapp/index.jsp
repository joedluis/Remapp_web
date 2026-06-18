<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Inicio</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">


</head>
<body>

<div class="contenedor-pagina">

    <div class="tarjeta-formulario">

        <h1>Bienvenido a Remapp</h1>
        <p>Opciones del sistema</p>

        <a href="agregarProducto.jsp" class="btn-link">
            Registrar Producto
        </a>

        <br><br>

        <a href="ProductServlet?action=listar" class="btn-link">
            Ver Productos
        </a>

    </div>
</div>
</body>
</html>