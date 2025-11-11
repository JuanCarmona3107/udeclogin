package controlador;

import dao.UsuarioDAO;
import model.Usuario;

public class UsuarioControler {

    private UsuarioDAO usuarioDAO;

    public UsuarioControler() {
        this.usuarioDAO = new UsuarioDAO();
    }


    public boolean registrarUsuario(String identificacion, String nombre, String apellido, String email, String contrasena) {
        // Validaciones básicas
        if (identificacion == null || identificacion.length() < 6 || identificacion.length() > 10) {
            System.out.println(" La identificación debe tener entre 6 y 10 números.");
            return false;
        }

        if (!nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚ ]+")) {
            System.out.println(" El nombre solo puede contener letras y espacios.");
            return false;
        }

        if (!apellido.matches("[a-zA-ZáéíóúÁÉÍÓÚ ]+")) {
            System.out.println(" El apellido solo puede contener letras y espacios.");
            return false;
        }

        String regexPassword = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=!]).{12,}$";
        if (!contrasena.matches(regexPassword)) {
            System.out.println(" La contraseña debe tener mínimo 12 caracteres, con mayúscula, minúscula, número y símbolo.");
            return false;
        }

        Usuario nuevo = new Usuario(identificacion, nombre, apellido, email, contrasena);
        return usuarioDAO.registrarUsuario(nuevo);
    }


    public Usuario validarLogin(String email, String contrasena) {
        if (email == null || email.isEmpty() || contrasena == null || contrasena.isEmpty()) {
            System.out.println(" Email y contraseña no pueden estar vacíos.");
            return null;
        }

        Usuario usuario = usuarioDAO.validarLogin(email, contrasena);
        if (usuario != null) {
            System.out.println(" Bienvenido, " + usuario.getNombre() + " " + usuario.getApellido());
        } else {
            System.out.println(" Credenciales incorrectas.");
        }
        return usuario;
    }
}
