package vista;

import controlador.UsuarioControler;
import model.Usuario;
import java.util.Scanner;

public class loginView {
    private final UsuarioControler controller;
    private final Scanner scanner;

    public loginView() {
        controller = new UsuarioControler();
        scanner = new Scanner(System.in);
    }


    public void mostrarMenu() {
        int opcion;
        do {
            System.out.println("\n===== SISTEMA DE LOGIN =====");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Iniciar sesión");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> registrarUsuario();
                case 2 -> iniciarSesion();
                case 3 -> System.out.println("👋 Saliendo del sistema...");
                default -> System.out.println("❌ Opción inválida. Intente de nuevo.");
            }
        } while (opcion != 3);
    }


    private void registrarUsuario() {
        System.out.println("\n--- REGISTRO DE USUARIO ---");

        System.out.print("Identificación: ");
        String id = scanner.nextLine();

        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();

        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();

        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Contraseña: ");
        String contrasena1 = scanner.nextLine();

        System.out.print("Confirme la contraseña: ");
        String contrasena2 = scanner.nextLine();

        if (!contrasena1.equals(contrasena2)) {
            System.out.println(" Las contraseñas no coinciden.");
            return;
        }

        boolean exito = controller.registrarUsuario(id, nombre, apellido, email, contrasena1);
        if (exito) {
            System.out.println(" Registro exitoso.");
        } else {
            System.out.println(" Error al registrar el usuario.");
        }
    }


    private void iniciarSesion() {
        System.out.println("\n--- INICIO DE SESIÓN ---");
        System.out.print("Email: ");
        String email = scanner.nextLine();

        System.out.print("Contraseña: ");
        String contrasena = scanner.nextLine();

        Usuario usuario = controller.validarLogin(email, contrasena);
        if (usuario != null) {
            System.out.println("\n🎉 Bienvenido " + usuario.getNombre() + " " + usuario.getApellido());
            System.out.println("Identificación: " + usuario.getId());
            System.out.println("Email: " + usuario.getEmail());
        } else {
            System.out.println(" Email o contraseña incorrectos.");
        }
    }


    private int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Ingrese un número válido: ");
            }
        }
    }
}
