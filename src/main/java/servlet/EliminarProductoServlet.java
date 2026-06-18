package servlet;

import dao.ProductoDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/EliminarProductoServlet")

public class EliminarProductoServlet
        extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        int id =
                Integer.parseInt(
                        request.getParameter(
                                "id"));

        ProductoDAO dao =
                new ProductoDAO();

        dao.eliminarProducto(id);

        response.sendRedirect(
                request.getContextPath()
                        + "/ProductServlet?action=listar");

    }

}