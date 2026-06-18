<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page isELIgnored="false" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport"
        content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
  <meta http-equiv="X-UA-Compatible" content="ie=edge">
  <title>Registro</title>

  <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<div class="contenedor-pagina">

  <div class="tarjeta-formulario">

    <h2>Agregar Producto</h2>

    <form action="${pageContext.request.contextPath}/ProductServlet" method="post">

      <input type="text" name="nombre" placeholder="Nombre del producto" required>

      <input type="number" name="precio" placeholder="Precio" required>

      <input type="number" name="stock" placeholder="Stock" required>

      <input type="text" name="id_categoria" placeholder="ID Categoría" required>

      <button class="btn-azul" type="submit">
        Guardar
      </button>

    </form>

  </div>

</div>


</body>
</html>