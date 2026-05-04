/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package carrera;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author LENOVO
 */
public class EstudianteDAO {
    
    // 1. Alta de Estudiante
    public boolean insertarEstudiante(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombre, matricula, carrera_id) VALUES (?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, estudiante.getNombre());
            ps.setString(2, estudiante.getMatricula());
            ps.setInt(3, estudiante.getCarreraId());
            
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 2. Eliminación de Estudiante
    public boolean eliminarEstudiante(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 3. Búsqueda de Estudiante por Matrícula
    public void buscarEstudiantePorMatricula(String matricula) {
        String sql = "SELECT e.id, e.nombre, e.matricula, c.nombre as carrera " +
                     "FROM estudiantes e " +
                     "LEFT JOIN carreras c ON e.carrera_id = c.id " +
                     "WHERE e.matricula = ?";
                     
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, matricula);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                System.out.println("--- Estudiante Encontrado ---");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Matrícula: " + rs.getString("matricula"));
                System.out.println("Carrera: " + (rs.getString("carrera") != null ? rs.getString("carrera") : "No asignada"));
            } else {
                System.out.println("No se encontró ningún estudiante con la matrícula: " + matricula);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 4. Asignar/Actualizar Carrera de un Estudiante
    public boolean asignarCarrera(int estudianteId, int carreraId) {
        String sql = "UPDATE estudiantes SET carrera_id = ? WHERE id = ?";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, carreraId);
            ps.setInt(2, estudianteId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 5. Asignar calificación de una materia a un estudiante
    public boolean registrarCalificacion(int estudianteId, int materiaId, double calificacion) {
        String sql = "INSERT INTO calificaciones (estudiante_id, materia_id, calificacion) VALUES (?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, estudianteId);
            ps.setInt(2, materiaId);
            ps.setDouble(3, calificacion);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}