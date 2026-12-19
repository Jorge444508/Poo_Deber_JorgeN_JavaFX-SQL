package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMySQL;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class EstudianteDAO {

    // RF06: Consultar todos los estudiantes
    public ArrayList<Estudiante> consultarEstudiantes() throws SQLException {
        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio FROM estudiantes";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Estudiante e = new Estudiante(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("carrera"),
                        rs.getInt("edad"),
                        rs.getDouble("promedio")
                );
                lista.add(e);
            }
        }
        return lista;
    }
}