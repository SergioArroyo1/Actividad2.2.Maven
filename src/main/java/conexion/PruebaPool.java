package conexion;

import java.sql.*;
import conexion.ConexionPool;

public class PruebaPool {
    public static void main(String[] args) {
        // Probar la obtención de conexiones desde el pool
        try (Connection con = ConexionPool.getConexion()) {
            System.out.println("✅ Conexión obtenida del pool con éxito.");

            // Mostrar metadatos
            DatabaseMetaData meta = con.getMetaData();
            System.out.println("🔹 Driver: " + meta.getDriverName());
            System.out.println("🔹 Versión del driver: " + meta.getDriverVersion());
            System.out.println("🔹 Base de datos: " + meta.getDatabaseProductName());
            System.out.println("🔹 Versión BD: " + meta.getDatabaseProductVersion());
            System.out.println("🔹 Usuario conectado: " + meta.getUserName());
            System.out.println("🔹 URL de conexión: " + meta.getURL());

            try (Statement st = con.createStatement();
                 ResultSet rs = st.executeQuery("SELECT * FROM empleados;")) {
                System.out.println("\n=== EMPLEADOS ===");
                while (rs.next()) {
                    System.out.printf("ID: %d | Nombre: %s | Salario: %.2f €%n",
                            rs.getInt("id"), rs.getString("nombre"), rs.getDouble("salario"));

                }
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener conexión del pool: " + e.getMessage());
        } finally {
            // Cerrar el pool al finalizar la aplicación
            ConexionPool.cerrarPool();
        }
    }
}