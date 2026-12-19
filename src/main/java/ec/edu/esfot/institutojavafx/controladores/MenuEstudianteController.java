package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuEstudianteController {

    @FXML private Label lblBienvenida;
    @FXML private Label lblPerfil;

    @FXML
    public void initialize() {
        Usuario u = Sesion.usuarioActual;
        if (u == null || !"ESTUDIANTE".equals(u.getPerfil())) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }
        lblBienvenida.setText("Bienvenido, " + u.getUsuario());
        lblPerfil.setText("Perfil: " + u.getPerfil());
    }

    @FXML
    private void verNotas() {
        HelloApplication.cambiarEscena("notas-view.fxml", "Mis Calificaciones");
    }

    @FXML
    private void cerrarSesion() {
        Sesion.usuarioActual = null;
        HelloApplication.cambiarEscena("login-view.fxml", "Login");
    }
}