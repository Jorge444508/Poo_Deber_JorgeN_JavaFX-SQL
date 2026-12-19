package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMySQL;
import ec.edu.esfot.institutojavafx.modelos.Nota;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class NotaDAO {

    // RF04: Consultar notas de un estudiante específico (JOIN para nombre asignatura)
    public ArrayList<Nota> consultarNotasPorEstudiante(int estudianteId) throws SQLException {
        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, n.asignatura_id, n.profesor_id, n.calificacion, " +
                "a.nombre AS nombre_asignatura " +
                "FROM notas n " +
                "INNER JOIN asignaturas a ON n.asignatura_id = a.id " +
                "WHERE n.estudiante_id = ?";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, estudianteId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Nota n = new Nota(
                            rs.getInt("id"),
                            rs.getInt("estudiante_id"),
                            rs.getInt("asignatura_id"),
                            rs.getInt("profesor_id"),
                            rs.getDouble("calificacion")
                    );
                    n.setNombreAsignatura(rs.getString("nombre_asignatura"));
                    lista.add(n);
                }
            }
        }
        return lista;
    }

    // RF10: Consultar todas las notas (JOIN estudiantes y asignaturas)
    public ArrayList<Nota> consultarTodasLasNotas() throws SQLException {
        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT n.id, n.estudiante_id, n.asignatura_id, n.profesor_id, n.calificacion, " +
                "CONCAT(e.nombre, ' ', e.apellido) AS nombre_estudiante, " +
                "a.nombre AS nombre_asignatura " +
                "FROM notas n " +
                "INNER JOIN estudiantes e ON n.estudiante_id = e.id " +
                "INNER JOIN asignaturas a ON n.asignatura_id = a.id";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Nota n = new Nota(
                        rs.getInt("id"),
                        rs.getInt("estudiante_id"),
                        rs.getInt("asignatura_id"),
                        rs.getInt("profesor_id"),
                        rs.getDouble("calificacion")
                );
                n.setNombreEstudiante(rs.getString("nombre_estudiante"));
                n.setNombreAsignatura(rs.getString("nombre_asignatura"));
                lista.add(n);
            }
        }
        return lista;
    }

    // RF09: Verificar si ya existe una nota para ese estudiante y asignatura
    public boolean existeNota(int estudianteId, int asignaturaId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM notas WHERE estudiante_id = ? AND asignatura_id = ?";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, estudianteId);
            ps.setInt(2, asignaturaId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        }
        return false;
    }

    // RF08: Registrar nueva nota
    public int registrarNota(Nota nota) throws SQLException {
        String sql = "INSERT INTO notas (estudiante_id, asignatura_id, profesor_id, calificacion) " +
                "VALUES (?, ?, ?, ?)";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, nota.getEstudianteId());
            ps.setInt(2, nota.getAsignaturaId());
            ps.setInt(3, nota.getProfesorId());
            ps.setDouble(4, nota.getCalificacion());

            return ps.executeUpdate();
        }
    }
}