package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String URL = "jdbc:mysql://localhost:3306/login";
    private static final String USER = "root";
    private static final String PASSWORD = "1034660820"; // tu contraseña real de MySQL (o vacío si no tiene)

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a la base de datos.");
        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }

        if (conn == null) {
            System.out.println("⚠️ La conexión devolvió null. Revisa los datos de conexión o si MySQL está encendido.");
        }

        return conn;
    }
}
