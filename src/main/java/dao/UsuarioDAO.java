package dao;

import model.Usuario;
import java.sql.*;

public class UsuarioDAO {


    public boolean registrarUsuario(Usuario user) {
        String sql = "INSERT INTO usuarios (identificacion, nombre, apellido, email, contrasena) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, user.getId());
            ps.setString(2, user.getNombre());
            ps.setString(3, user.getApellido());
            ps.setString(4, user.getEmail());
            ps.setString(5, user.getContraseña());

            ps.executeUpdate();
            System.out.println(" Usuario registrado correctamente.");
            return true;
        } catch (SQLException e) {
            System.out.println(" Error al registrar usuario: " + e.getMessage());
            return false;
        }
    }


    public Usuario validarLogin(String email, String contrasena) {
        String sql = "SELECT * FROM usuarios WHERE email = ? AND contrasena = ?";

        try (Connection conn = Conexion.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Usuario(
                        rs.getString("identificacion"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("email"),
                        rs.getString("contrasena")
                );
            }
        } catch (SQLException e) {
            System.out.println(" Error al validar login: " + e.getMessage());
        }
        return null;
    }
}
