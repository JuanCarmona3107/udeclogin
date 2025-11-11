package dao; // 👈 asegúrate que esté en el mismo paquete que Conexion.java

public class TestConexion {
    public static void main(String[] args) {
        System.out.println("🔍 Probando conexión a MySQL...");
        Conexion.getConnection();
        System.out.println("🔁 Prueba finalizada.");
    }
}
