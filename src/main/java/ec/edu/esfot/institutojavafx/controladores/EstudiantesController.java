package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.dao.EstudianteDAO;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.ArrayList;

public class EstudiantesController {

    @FXML private TableView<Estudiante> tablaEstudiantes;
    @FXML private TableColumn<Estudiante, Integer> colId;
    @FXML private TableColumn<Estudiante, String> colNombre;
    @FXML private TableColumn<Estudiante, String> colApellido;
    @FXML private TableColumn<Estudiante, String> colCarrera;
    @FXML private TableColumn<Estudiante, Integer> colEdad;
    @FXML private TableColumn<Estudiante, Double> colPromedio;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();

    @FXML
    public void initialize() {
        if (Sesion.usuarioActual == null || !"PROFESOR".equals(Sesion.usuarioActual.getPerfil())) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }

        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()).asObject());
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colApellido.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getApellido()));
        colCarrera.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCarrera()));
        colEdad.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getEdad()).asObject());
        colPromedio.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getPromedio()));

        try {
            ArrayList<Estudiante> lista = estudianteDAO.consultarEstudiantes();
            tablaEstudiantes.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void volver() {
        HelloApplication.cambiarEscena("profesor-menu-view.fxml", "Menú Profesor");
    }
}