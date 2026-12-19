package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.dao.NotaDAO;
import ec.edu.esfot.institutojavafx.modelos.Nota;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.ArrayList;

public class NotasController {

    @FXML private Label lblTitulo;
    @FXML private TableView<Nota> tablaNotas;
    @FXML private TableColumn<Nota, String> colEstudiante;
    @FXML private TableColumn<Nota, String> colAsignatura;
    @FXML private TableColumn<Nota, Double> colCalificacion;

    private final NotaDAO notaDAO = new NotaDAO();

    @FXML
    public void initialize() {
        Usuario u = Sesion.usuarioActual;
        if (u == null) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }

        if ("ESTUDIANTE".equals(u.getPerfil())) {
            // RF04: solo sus notas
            lblTitulo.setText("Mis calificaciones");
            colEstudiante.setVisible(false); // No mostrar columna de estudiante
            colAsignatura.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombreAsignatura()));
            colCalificacion.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getCalificacion()));

            try {
                ArrayList<Nota> lista = notaDAO.consultarNotasPorEstudiante(u.getEstudianteId());
                tablaNotas.setItems(FXCollections.observableArrayList(lista));
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else if ("PROFESOR".equals(u.getPerfil())) {
            // RF10: todas las notas con JOIN
            lblTitulo.setText("Todas las calificaciones");
            colEstudiante.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombreEstudiante()));
            colAsignatura.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombreAsignatura()));
            colCalificacion.setCellValueFactory(cell -> new SimpleObjectProperty<>(cell.getValue().getCalificacion()));

            try {
                ArrayList<Nota> lista = notaDAO.consultarTodasLasNotas();
                tablaNotas.setItems(FXCollections.observableArrayList(lista));
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
        }
    }

    @FXML
    private void volver() {
        Usuario u = Sesion.usuarioActual;
        if (u == null) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
        } else if ("ESTUDIANTE".equals(u.getPerfil())) {
            HelloApplication.cambiarEscena("estudiante-menu-view.fxml", "Menú Estudiante");
        } else {
            HelloApplication.cambiarEscena("profesor-menu-view.fxml", "Menú Profesor");
        }
    }
}