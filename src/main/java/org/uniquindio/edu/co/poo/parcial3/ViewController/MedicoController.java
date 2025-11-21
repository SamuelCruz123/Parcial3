package org.uniquindio.edu.co.poo.parcial3.ViewController;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.uniquindio.edu.co.poo.parcial3.Model.BaseDatosClinica;
import org.uniquindio.edu.co.poo.parcial3.Model.Medico;

import java.time.LocalDate;

public class MedicoController {

    @FXML private TableView<Medico> tablaMedicos;
    @FXML private TableColumn<Medico, String> colId, colNombre, colEmail, colTelefono, colEspecialidad;
    @FXML private TableColumn<Medico, String> colLicencia, colConsultorio;
    @FXML private TableColumn<Medico, LocalDate> colFechaNacimiento;

    @FXML private TextField txtId, txtNombre, txtEmail, txtTelefono;
    @FXML private TextField txtLicencia, txtConsultorio;
    @FXML private DatePicker dateFechaNacimiento;
    @FXML private ComboBox<String> comboEspecialidad;

    @FXML private Button btnAgregar, btnEditar, btnEliminar, btnLimpiar;

    private ObservableList<Medico> listaMedicos;
    private BaseDatosClinica db;

    @FXML
    public void initialize() {

        db = BaseDatosClinica.getInstance();
        configurarTabla();
        cargarDatos();
        configurarEventos();

        comboEspecialidad.setItems(
                FXCollections.observableArrayList(
                        "Cardiología", "Pediatría", "Dermatología", "Neurología", "Oncología"
                )
        );
    }

    private void configurarTabla() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colEspecialidad.setCellValueFactory(new PropertyValueFactory<>("especialidad"));
        colFechaNacimiento.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));
        colLicencia.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getLicencia()));
        colConsultorio.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getConsultorio()));

        tablaMedicos.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> mostrarDetallesMedico(newSel)
        );
    }

    private void cargarDatos() {
        listaMedicos = FXCollections.observableArrayList(db.getMedicos());
        tablaMedicos.setItems(listaMedicos);
    }

    private void configurarEventos() {
        btnAgregar.setOnAction(e -> crearMedico());
        btnEditar.setOnAction(e -> editarMedico());
        btnEliminar.setOnAction(e -> eliminarMedico());
        btnLimpiar.setOnAction(e -> limpiarCampos());
    }

    private void crearMedico() {
        if (!validarCampos()) return;

        try {
            Medico nuevoMedico = new Medico.Builder()
                    .id(txtId.getText().trim())
                    .nombre(txtNombre.getText().trim())
                    .email(txtEmail.getText().trim())
                    .telefono(txtTelefono.getText().trim())
                    .fechaNacimiento(dateFechaNacimiento.getValue())
                    .especialidad(comboEspecialidad.getValue())
                    .licencia(txtLicencia.getText().trim())
                    .consultorio(txtConsultorio.getText().trim())
                    .build();

            db.agregarMedico(nuevoMedico);
            listaMedicos.add(nuevoMedico);

            limpiarCampos();
            mostrarAlerta("Éxito", "Médico agregado correctamente", Alert.AlertType.INFORMATION);

        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo crear el médico: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    private void editarMedico() {

        Medico m = tablaMedicos.getSelectionModel().getSelectedItem();
        if (m == null) {
            mostrarAlerta("Advertencia", "Seleccione un médico para editar.", Alert.AlertType.WARNING);
            return;
        }

        if (!validarCampos()) return;

        m.setId(txtId.getText());
        m.setNombre(txtNombre.getText());
        m.setEmail(txtEmail.getText());
        m.setTelefono(txtTelefono.getText());
        m.setFechaNacimiento(dateFechaNacimiento.getValue());
        m.setEspecialidad(comboEspecialidad.getValue());
        m.setLicencia(txtLicencia.getText());
        m.setConsultorio(txtConsultorio.getText());

        tablaMedicos.refresh();
        mostrarAlerta("Éxito", "Médico actualizado.", Alert.AlertType.INFORMATION);
    }

    private void eliminarMedico() {
        Medico m = tablaMedicos.getSelectionModel().getSelectedItem();

        if (m == null) {
            mostrarAlerta("Advertencia", "Seleccione un médico para eliminar.", Alert.AlertType.WARNING);
            return;
        }

        db.getMedicos().remove(m);
        listaMedicos.remove(m);

        limpiarCampos();
        mostrarAlerta("Éxito", "Médico eliminado.", Alert.AlertType.INFORMATION);
    }

    private void mostrarDetallesMedico(Medico m) {
        if (m == null) return;

        txtId.setText(m.getId());
        txtNombre.setText(m.getNombre());
        txtEmail.setText(m.getEmail());
        txtTelefono.setText(m.getTelefono());
        comboEspecialidad.setValue(m.getEspecialidad());
        dateFechaNacimiento.setValue(m.getFechaNacimiento());
        txtLicencia.setText(m.getLicencia());
        txtConsultorio.setText(m.getConsultorio());
    }

    private void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtEmail.clear();
        txtTelefono.clear();
        comboEspecialidad.setValue(null);
        dateFechaNacimiento.setValue(null);
        txtLicencia.clear();
        txtConsultorio.clear();

        tablaMedicos.getSelectionModel().clearSelection();
    }

    private boolean validarCampos() {

        if (txtId.getText().isEmpty() ||
                txtNombre.getText().isEmpty() ||
                comboEspecialidad.getValue() == null ||
                dateFechaNacimiento.getValue() == null) {

            mostrarAlerta("Validación", "Debe completar todos los campos obligatorios.", Alert.AlertType.WARNING);
            return false;
        }
        return true;
    }

    private void mostrarAlerta(String titulo, String mensaje, Alert.AlertType tipo) {
        Alert a = new Alert(tipo);
        a.setTitle(titulo);
        a.setHeaderText(null);
        a.setContentText(mensaje);
        a.showAndWait();
    }

    public void actualizarTabla() {
        listaMedicos.setAll(db.getMedicos());
        tablaMedicos.refresh();
    }
}
