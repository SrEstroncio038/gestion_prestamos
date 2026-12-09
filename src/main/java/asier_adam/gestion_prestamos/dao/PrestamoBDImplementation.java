package asier_adam.gestion_prestamos.dao;

import asier_adam.gestion_prestamos.model.Material;
import asier_adam.gestion_prestamos.model.Prestamo;
import asier_adam.gestion_prestamos.util.DatabaseConnection;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;

public class PrestamoBDImplementation implements PrestamoDAO {

    private static PrestamoBDImplementation instance;

    public static PrestamoBDImplementation getInstance() {
        if (instance == null) {
            instance = new PrestamoBDImplementation();
        }
        return instance;
    }

    private Connection conn;
    private PreparedStatement stmt;

    final String SQLREGISTRARMATERIAL = "INSERT INTO material (nombre, stock) VALUES (?, ?)";
    final String SQLCOMPROBARMATERIAL = "SELECT * FROM material WHERE nombre = ?";
    final String SQLBUSCARMATERIAL = "SELECT * FROM material WHERE id = ?";
    final String SQLRESTARSTOCK = "UPDATE material SET stock = stock - 1 WHERE id = ? AND stock > 0";
    final String SQLINSERTARPRESTAMO = "INSERT INTO prestamo (material_id, solicitante, fecha_prestamo, fecha_limite) VALUES (?, ?, ?, ?)";

    private PrestamoBDImplementation() {
        this.conn = DatabaseConnection.getInstance().getConnection();
    }

    @Override
    public boolean registrarMaterial(Material material) {
        boolean added = false;
        if (comprobarMaterial(material.getNombre()) == null) {
            try {
                stmt = conn.prepareStatement(SQLREGISTRARMATERIAL, Statement.RETURN_GENERATED_KEYS);
                stmt.setString(1, material.getNombre());
                stmt.setInt(2, material.getStock());

                int resultado = stmt.executeUpdate();
                if (resultado > 0) {
                    ResultSet keys = stmt.getGeneratedKeys();
                    if (keys.next()) {
                        material.setId(keys.getInt(1));
                    }
                    keys.close();
                    added = true;
                }
                stmt.close();
            } catch (SQLException e) {
                System.out.println("Error insertando el material: " + e.getMessage());
            }
        } else {
            System.out.println("El material que intentas añadir ya existe.");
        }
        return added;
    }

    private Material comprobarMaterial(String nombre) {
        Material material = null;
        try {
            stmt = conn.prepareStatement(SQLCOMPROBARMATERIAL);
            stmt.setString(1, nombre);
            ResultSet resultado = stmt.executeQuery();
            if (resultado.next()) {
                material = leerMaterial(resultado);
            }
            resultado.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error comprobando el material: " + e.getMessage());
        }
        return material;
    }

    private Material buscarMaterial(int id) {
        Material material = null;
        try {
            stmt = conn.prepareStatement(SQLBUSCARMATERIAL);
            stmt.setInt(1, id);
            ResultSet resultado = stmt.executeQuery();
            if (resultado.next()) {
                material = leerMaterial(resultado);
            }
            resultado.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error buscando el material: " + e.getMessage());
        }
        return material;
    }

    @Override
    public Prestamo prestar(int materialId, String solicitante, int dias) {
        Prestamo prestamo = null;
        Material material = buscarMaterial(materialId);
        if (material == null) {
            System.out.println("Material inexistente: " + materialId);
            return null;
        }
        try {
            stmt = conn.prepareStatement(SQLRESTARSTOCK);
            stmt.setInt(1, materialId);
            int filas = stmt.executeUpdate();
            stmt.close();

            if (filas == 0) {
                System.out.println("No hay stock disponible.");
                return null;
            }

            LocalDate hoy = LocalDate.now();
            prestamo = new Prestamo();
            prestamo.setMaterialId(materialId);
            prestamo.setMaterialNombre(material.getNombre());
            prestamo.setSolicitante(solicitante);
            prestamo.setFechaPrestamo(hoy);
            prestamo.setFechaLimite(hoy.plusDays(dias));

            stmt = conn.prepareStatement(SQLINSERTARPRESTAMO, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, materialId);
            stmt.setString(2, solicitante);
            stmt.setDate(3, Date.valueOf(prestamo.getFechaPrestamo()));
            stmt.setDate(4, Date.valueOf(prestamo.getFechaLimite()));
            stmt.executeUpdate();
            ResultSet keys = stmt.getGeneratedKeys();
            if (keys.next()) {
                prestamo.setId(keys.getInt(1));
            }
            keys.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error registrando el préstamo: " + e.getMessage());
            prestamo = null;
        }
        return prestamo;
    }

    private Material leerMaterial(ResultSet resultado) throws SQLException {
        Material material = new Material();
        material.setId(resultado.getInt("id"));
        material.setNombre(resultado.getString("nombre"));
        material.setStock(resultado.getInt("stock"));
        return material;
    }
}