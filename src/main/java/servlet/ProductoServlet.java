package servlet;

import dao.ProductoDAO;
import modelo.Producto;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/ProductServlet")
public class ProductoServlet extends HttpServlet {

    ProductoDAO dao = new ProductoDAO();

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        String nombre =
                request.getParameter(
                        "nombre");

        double precio = Double.parseDouble(
                request.getParameter(
                        "precio"));

        int stock = Integer.parseInt(
                request.getParameter(
                        "stock"));

        String id_categoria = request.getParameter("id_categoria");

        if (id_categoria == null || id_categoria.isEmpty()) {
            response.sendRedirect("agregarProducto.jsp?error=categoria");
            return;
        }

        // VALIDAR SI EL PRODUCTO YA EXISTE
        if (dao.existeProducto(nombre)) {

            response.sendRedirect(
                    "agregarProducto.jsp?error=duplicado");

            return;
        }

        int idCategoria = Integer.parseInt(id_categoria);

        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setPrecio(precio);
        producto.setStock(stock);
        producto.setIdCategoria(id_categoria);

        dao.insertar(producto);

        // ✔ IMPORTANTE: redirige correctamente
        response.sendRedirect(request.getContextPath() + "/ProductServlet?action=listar");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        System.out.println("Entrando a listar productos");

        String action = request.getParameter("action");

        if ("listar".equals(action)) {

            List<Producto> lista = dao.listarProductos();

            System.out.println("Cantidad de productos: " + lista.size());

            request.setAttribute("lista", lista);

            request.getRequestDispatcher("/listarProductos.jsp")
                    .forward(request, response);
        }
    }
}