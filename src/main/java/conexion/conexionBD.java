package conexion;

import java.sql.Connection;
import  java.sql.DriverManager;
import java.sql.SQLException;

public class conexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/remapp_db" ;
    private static final String USUARIO = "root";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() throws SQLException {


        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

        return DriverManager.getConnection(
                URL,
                USUARIO,
                PASSWORD
        );
    }
}
