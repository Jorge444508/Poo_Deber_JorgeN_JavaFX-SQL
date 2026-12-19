package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MenuProfesorController {

    @FXML private Label lblBienvenida;

    @FXML
    public void initialize() {
        Usuario u = Sesion.usuarioActual;
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }
        lblBienvenida.setText("Bienvenido, " + u.getUsuario());
    }

    @FXML
    private void verEstudiantes() {
        HelloApplication.cambiarEscena("estudiantes-view.fxml", "Estudiantes");
    }

    @FXML
    private void verAsignaturas() {
        HelloApplication.cambiarEscena("asignaturas-view.fxml", "Asignaturas");
    }

    @FXML
    private void registrarNota() {
        HelloApplication.cambiarEscena("registrar-nota-view.fxml", "Registrar Calificación");
    }

    @FXML
    private void consultarNotas() {
        HelloApplication.cambiarEscena("notas-view.fxml", "Todas las Calificaciones");
    }

    @FXML
    private void cerrarSesion() {
        Sesion.usuarioActual = null;
        HelloApplication.cambiarEscena("login-view.fxml", "Login");
    }
}