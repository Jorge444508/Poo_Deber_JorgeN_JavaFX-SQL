package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.dao.UsuarioDAO;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.SQLException;

public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;
    @FXML private Label lblMensaje;

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String contrasena = txtPassword.getText().trim();

        if (usuario.isEmpty() || contrasena.isEmpty()) {
            lblMensaje.setText("Complete todos los campos.");
            return;
        }

        try {
            Usuario u = usuarioDAO.autenticar(usuario, contrasena);
            if (u == null) {
                lblMensaje.setText("Credenciales incorrectas.");
                return;
            }

            Sesion.usuarioActual = u;

            if ("ESTUDIANTE".equals(u.getPerfil())) {
                HelloApplication.cambiarEscena("estudiante-menu-view.fxml", "Menú Estudiante");
            } else if ("PROFESOR".equals(u.getPerfil())) {
                HelloApplication.cambiarEscena("profesor-menu-view.fxml", "Menú Profesor");
            } else {
                lblMensaje.setText("Perfil no reconocido.");
                Sesion.usuarioActual = null;
            }

        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con la base de datos.");
            e.printStackTrace();
        }
    }

    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtPassword.clear();
        lblMensaje.setText("");
    }
}