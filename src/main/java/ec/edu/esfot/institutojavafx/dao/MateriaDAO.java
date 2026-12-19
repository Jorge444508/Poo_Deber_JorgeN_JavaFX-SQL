package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMySQL;
import ec.edu.esfot.institutojavafx.modelos.Materia;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class MateriaDAO {

    // RF07: Consultar todas las asignaturas desde la tabla asignaturas
    public ArrayList<Materia> consultarMaterias() throws SQLException {
        ArrayList<Materia> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Materia m = new Materia(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getInt("creditos")
                );
                lista.add(m);
            }
        }
        return lista;
    }
}