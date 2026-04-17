package org.example;

import java.sql.*;


import static org.example.Conexion.getConnection;

public class buscarPorNombre {
    public static void main(String[] args) {
        buscarPorNombre("s");
        buscarPorNombre("r");
        buscarPorNombre("n");
    }

    public static void buscarPorNombre(String texto) {

        String sql = "SELECT id, nombre, salario FROM empleado " +
                "WHERE nombre LIKE ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");      // % añadido en Java, no en el SQL

            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\n--- RESULTADOS para '" + texto + "' ---");
                while (rs.next()) {
                    System.out.printf("%-5d %-20s %.2f%n",
                            rs.getInt("id"),
                            rs.getString("nombre"),
                            rs.getDouble("salario")
                    );
                }
            }

        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        }
    }
}