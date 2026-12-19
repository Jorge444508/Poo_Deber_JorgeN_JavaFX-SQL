package ec.edu.esfot.institutojavafx.controladores;

import ec.edu.esfot.institutojavafx.HelloApplication;
import ec.edu.esfot.institutojavafx.Sesion;
import ec.edu.esfot.institutojavafx.dao.EstudianteDAO;
import ec.edu.esfot.institutojavafx.dao.MateriaDAO;
import ec.edu.esfot.institutojavafx.dao.NotaDAO;
import ec.edu.esfot.institutojavafx.dao.UsuarioDAO;
import ec.edu.esfot.institutojavafx.modelos.Estudiante;
import ec.edu.esfot.institutojavafx.modelos.Materia;
import ec.edu.esfot.institutojavafx.modelos.Nota;
import ec.edu.esfot.institutojavafx.modelos.Usuario;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.sql.SQLException;
import java.util.ArrayList;

public class RegistrarNotaController {

    @FXML private ComboBox<Estudiante> cmbEstudiante;
    @FXML private ComboBox<Materia> cmbAsignatura;
    @FXML private TextField txtCalificacion;
    @FXML private Label lblResultado;

    private final EstudianteDAO estudianteDAO = new EstudianteDAO();
    private final MateriaDAO materiaDAO = new MateriaDAO();
    private final NotaDAO notaDAO = new NotaDAO();
    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    private int profesorId = -1;

    @FXML
    public void initialize() {
        Usuario u = Sesion.usuarioActual;

        // RF09: Verificar que el usuario autenticado sea PROFESOR
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            HelloApplication.cambiarEscena("login-view.fxml", "Login");
            return;
        }

        try {
            // Obtener profesor responsable del usuario autenticado
            profesorId = usuarioDAO.obtenerIdProfesor(u.getId());
            if (profesorId == -1) {
                lblResultado.setText("El usuario no tiene perfil de profesor válido.");
                return;
            }

            // Cargar ComboBox dinámicamente desde MySQL
            ArrayList<Estudiante> estudiantes = estudianteDAO.consultarEstudiantes();
            cmbEstudiante.setItems(FXCollections.observableArrayList(estudiantes));

            ArrayList<Materia> materias = materiaDAO.consultarMaterias();
            cmbAsignatura.setItems(FXCollections.observableArrayList(materias));

        } catch (SQLException e) {
            lblResultado.setText("Error al cargar datos desde la base de datos.");
            e.printStackTrace();
        }
    }

    @FXML
    private void registrar() {
        // Validar que el usuario siga siendo profesor
        Usuario u = Sesion.usuarioActual;
        if (u == null || !"PROFESOR".equals(u.getPerfil())) {
            lblResultado.setText("Acceso denegado.");
            return;
        }

        Estudiante est = cmbEstudiante.getValue();
        Materia mat = cmbAsignatura.getValue();

        // RF09: Seleccionar estudiante y asignatura existentes
        if (est == null) {
            lblResultado.setText("Debe seleccionar un estudiante.");
            return;
        }
        if (mat == null) {
            lblResultado.setText("Debe seleccionar una asignatura.");
            return;
        }

        // RF09: Validar calificación numérica y finita entre 0 y 10
        double calificacion;
        try {
            String texto = txtCalificacion.getText().trim();
            if (texto.isEmpty()) {
                lblResultado.setText("Ingrese una calificación.");
                return;
            }
            calificacion = Double.parseDouble(texto);

            if (!Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10) {
                lblResultado.setText("La calificación debe estar entre 0 y 10.");
                return;
            }
        } catch (NumberFormatException e) {
            lblResultado.setText("Ingrese un número válido para la calificación.");
            return;
        }

        try {
            // RF09: Impedir nota duplicada
            if (notaDAO.existeNota(est.getId(), mat.getId())) {
                lblResultado.setText("Ya existe una calificación registrada para este estudiante y asignatura.");
                return;
            }

            Nota nueva = new Nota(0, est.getId(), mat.getId(), profesorId, calificacion);
            int filas = notaDAO.registrarNota(nueva);

            if (filas == 1) {
                lblResultado.setText("Calificación registrada correctamente.");
                limpiar();
            } else {
                lblResultado.setText("No se pudo registrar la calificación.");
            }

        } catch (SQLException e) {
            // Captura también el error de restricción UNIQUE si ocurre por concurrencia
            lblResultado.setText("No se pudo registrar la calificación. Verifique los datos.");
            e.printStackTrace();
        }
    }

    @FXML
    private void limpiar() {
        cmbEstudiante.setValue(null);
        cmbAsignatura.setValue(null);
        txtCalificacion.clear();
        lblResultado.setText("");
    }

    @FXML
    private void volver() {
        HelloApplication.cambiarEscena("profesor-menu-view.fxml", "Menú Profesor");
    }
}