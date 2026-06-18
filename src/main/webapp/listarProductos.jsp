<%@ page import="java.util.*, modelo.Producto" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.util.Locale" %>

<html>
<head>
    <link rel="stylesheet" href="css/styles.css">
    <title>Lista de Productos</title>
</head>

<body>

<div class="contenedor-pagina">
    <div class="tarjeta-formulario">

        <h2>Lista de Productos</h2>

        <%
            List<Producto> listaTest =
                    (List<Producto>) request.getAttribute("lista");

            if(listaTest != null){
                out.println("Productos encontrados: "
                        + listaTest.size());
            }else{
                out.println("La lista es nula");
            }
        %>

        <table class="tabla-productos">
    <tr>
        <th>ID</th>
        <th>Nombre</th>
        <th>Precio</th>
        <th>Stock</th>
        <th>Categoria</th>
        <th>Acciones</th>
    </tr>

    <%
        List<Producto> lista = (List<Producto>) request.getAttribute("lista");

        if (lista != null) {
            for (Producto p : lista) {
    %>

    <tr>
        <td><%= p.getIdProducto() %></td>
        <td><%= p.getNombre() %></td>
        <td>
            <%
                NumberFormat moneda =
                        NumberFormat.getCurrencyInstance(
                                new Locale("es","CO"));
                out.print(moneda.format(p.getPrecio()));
            %>
        </td>
        <td><%= p.getStock() %></td>
        <td><%= p.getIdCategoria() %></td>

        <td>

            <a class="btn-eliminar"
               href="EliminarProductoServlet?id=<%= p.getIdProducto() %>"
               onclick="return confirm('¿Desea eliminar este producto?')">

                Eliminar

            </a>

        </td>

    </tr>

    <%
            }
        }
    %>

        </table>

    </div>
</div>

</body>
</html>