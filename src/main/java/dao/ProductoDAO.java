package dao;

import conexion.conexionBD;
import modelo.Producto;

import java.sql.*;
import  java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    public boolean existeProducto(String nombre) {

        String sql =
                "SELECT * FROM productos WHERE nombre=?";

        try (Connection con = conexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, nombre);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

//insertar productos
    public void insertar(Producto p) {

        String sql = "INSERT INTO productos(id_producto, nombre, precio, stock, id_categoria) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = conexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // 🔍 DEBUG DE CONEXIÓN
            System.out.println("Conectando a BD...");
            System.out.println("Conectado OK");

            ps.setInt(1, p.getIdProducto());
            ps.setString(2, p.getNombre());
            ps.setDouble(3, p.getPrecio());
            ps.setInt(4, p.getStock());
            ps.setString(5, p.getIdCategoria());

            int filas = ps.executeUpdate();
            System.out.println("FILAS INSERTADAS: " + filas);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //eliminar productos
    public boolean eliminarProducto(int idProducto) {

        String sql =
                "DELETE FROM productos WHERE id_producto=?";

        try (Connection con = conexionBD.getConnection();
             PreparedStatement ps =
                     con.prepareStatement(sql)) {

            ps.setInt(1, idProducto);

            int filas = ps.executeUpdate();

            return filas > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    //listar productos

    public List<Producto> listarProductos() {

        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT * FROM productos";

            try (Connection con = conexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                System.out.println("Producto: " + rs.getString("nombre"));

                Producto p = new Producto();
                p.setIdProducto(rs.getInt("id_producto"));
                p.setNombre(rs.getString("nombre"));
                p.setPrecio(rs.getDouble("precio"));
                p.setStock(rs.getInt("stock"));
                p.setIdCategoria(rs.getString("id_categoria"));

                System.out.println("Producto encontrado: " + p.getNombre());

                lista.add(p);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }
}


