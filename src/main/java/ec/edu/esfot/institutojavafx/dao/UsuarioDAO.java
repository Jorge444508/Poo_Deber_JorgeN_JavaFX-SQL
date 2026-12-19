package ec.edu.esfot.institutojavafx.dao;

import ec.edu.esfot.institutojavafx.conexiones.conectorMySQL;
import ec.edu.esfot.institutojavafx.modelos.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    // Autentica comparando SHA2 en MySQL (RF01)
    public Usuario autenticar(String usuario, String contrasena) throws SQLException {
        String sql = "SELECT id, usuario, contrasena, perfil, estudiante_id " +
                "FROM usuarios WHERE usuario = ? AND contrasena = SHA2(?, 256)";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String user = rs.getString("usuario");
                    String pass = rs.getString("contrasena");
                    String perfil = rs.getString("perfil");
                    int estIdInt = rs.getInt("estudiante_id");
                    Integer estudianteId = rs.wasNull() ? null : estIdInt;

                    return new Usuario(id, user, pass, perfil, estudianteId);
                }
            }
        }
        return null; // Credenciales incorrectas
    }

    // Obtiene el ID del profesor autenticado y valida que sea PROFESOR (RF08 / RF09)
    public int obtenerIdProfesor(int usuarioId) throws SQLException {
        String sql = "SELECT id FROM usuarios WHERE id = ? AND perfil = 'PROFESOR'";

        try (Connection c = conectorMySQL.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id");
                }
            }
        }
        return -1; // No es profesor o no existe
    }
}