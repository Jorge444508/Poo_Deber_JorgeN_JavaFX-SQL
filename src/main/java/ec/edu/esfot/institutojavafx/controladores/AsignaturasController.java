package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.dao.MateriaDAO;
import ec.edu.esfot.institutojavafx.modelos.Materia;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.sql.SQLException;
import java.util.ArrayList;

public class AsignaturasController {

    @FXML private TableView<Materia> tablaAsignaturas;
    @FXML private TableColumn<Materia, Integer> colId;
    @FXML private TableColumn<Materia, String> colNombre;
    @FXML private TableColumn<Materia, Integer> colCreditos;

    private final MateriaDAO materiaDAO = new MateriaDAO();

    @FXML
    public void initialize() {
        if (Sesion.usuarioActual == null || !"PROFESOR".equals(Sesion.usuarioActual.getPerfil())) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }

        colId.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getId()).asObject());
        colNombre.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getNombre()));
        colCreditos.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().getCreditos()).asObject());

        try {
            ArrayList<Materia> lista = materiaDAO.consultarMaterias();
            tablaAsignaturas.setItems(FXCollections.observableArrayList(lista));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void volver() {
        HelloApplication.cambiarEscena("profesor-menu-view.fxml", "Menú Profesor");
    }
}