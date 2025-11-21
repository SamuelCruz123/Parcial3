package org.uniquindio.edu.co.poo.parcial3.ViewController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import org.uniquindio.edu.co.poo.parcial3.Model.*;

import java.time.LocalDate;

public class PacienteController {

    @FXML
    private TableView<Paciente> tablaPacientes;

    @FXML
    private TableColumn<Paciente, String> colId, colNombre, colEmail, colTelefono, colTipoSangre;

    @FXML
    private TableColumn<Paciente, LocalDate> colFechaNacimiento;

    @FXML
    private TextField txtId, txtNombre, txtEmail, txtTelefono, txtTipoSangre;

    @FXML
    private DatePicker dateFechaNacimiento;

    @FXML
    private Button btnAgregar, btnEditar, btnEliminar, btnLimpiar;

    private ObservableList<Paciente> listaPacientes;

    private BaseDatosClinica db;

    @FXML
    public void initialize() {
        db = BaseDatosClinica.getInstance();
        configurarTabla();
        cargarDatos();
        configurarEventos();
    }


    private void configurarTabla() {

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        colTelefono.setCellValueFactory(new PropertyValueFactory<>("telefono"));
        colTipoSangre.setCellValueFactory(new PropertyValueFactory<>("tipoSangre"));
        colFechaNacimiento.setCellValueFactory(new PropertyValueFactory<>("fechaNacimiento"));

        tablaPacientes.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> mostrarDetallesPaciente(newSel)
        );
    }


    private void cargarDatos() {
        listaPacientes = FXCollections.observableArrayList(db.getPacientes());
        tablaPacientes.setItems(listaPacientes);
    }


    private void configurarEventos() {
        btnAgregar.setOnAction(e -> agregarPaciente());
        btnEditar.setOnAction(e -> editarPaciente());
        btnEliminar.setOnAction(e -> eliminarPaciente());
        btnLimpiar.setOnAction(e -> limpiarCampos());
    }


    private void agregarPaciente() {
        if (!validarCampos()) return;

        try {
            Paciente p = new Paciente(
                    txtTipoSangre.getText(),
                    txtId.getText(),
                    txtNombre.getText(),
                    txtEmail.getText(),
                    txtTelefono.getText(),
                    dateFechaNacimiento.getValue()
            );

            // Agregar a la BD
            db.agregarPaciente(p);
            listaPacientes.add(p);

            mostrarAlerta("Éxito", "Paciente agregado correctamente", Alert.AlertType.INFORMATION);
            limpiarCampos();

        } catch (Exception e) {
            mostrarAlerta("Error", "No se pudo agregar el paciente: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    private void editarPaciente() {
        Paciente seleccionado = tablaPacientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Advertencia", "Seleccione un paciente para editar", Alert.AlertType.WARNING);
            return;
        }

        try {
            seleccionado.setId(txtId.getText());
            seleccionado.setNombre(txtNombre.getText());
            seleccionado.setEmail(txtEmail.getText());
            seleccionado.setTelefono(txtTelefono.getText());
            seleccionado.setTipoSangre(txtTipoSangre.getText());
            seleccionado.setFechaNacimiento(dateFechaNacimiento.getValue());

            tablaPacientes.refresh();
            mostrarAlerta("Éxito", "Paciente actualizado correctamente", Alert.AlertType.INFORMATION);

        } catch (Exception e) {
            mostrarAlerta("Error", "Error al actualizar paciente: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }

    // ============================================================
    // ELIMINAR PACIENTE
    // ============================================================
    private void eliminarPaciente() {
        Paciente seleccionado = tablaPacientes.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta("Advertencia", "Seleccione un paciente para eliminar", Alert.AlertType.WARNING);
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmar eliminación");
        alert.setContentText("¿Desea eliminar al paciente: " + seleccionado.getNombre() + "?");

        if (alert.showAndWait().get() == ButtonType.OK) {
            db.getPacientes().remove(seleccionado);
            listaPacientes.remove(seleccionado);
            limpiarCampos();

            mostrarAlerta("Éxito", "Paciente eliminado correctamente", Alert.AlertType.INFORMATION);
        }
    }


    private void mostrarDetallesPaciente(Paciente p) {
        if (p == null) return;

        txtId.setText(p.getId());
        txtNombre.setText(p.getNombre());
        txtEmail.setText(p.getEmail());
        txtTelefono.setText(p.getTelefono());
        txtTipoSangre.setText(p.getTipoSangre());
        dateFechaNacimiento.setValue(p.getFechaNacimiento());
    }


    private void limpiarCampos() {
        txtId.clear();
        txtNombre.clear();
        txtEmail.clear();
        txtTelefono.clear();
        txtTipoSangre.clear();
        dateFechaNacimiento.setValue(null);

        tablaPacientes.getSelectionModel().clearSelection();
    }


    private boolean validarCampos() {
        if (txtId.getText().isEmpty() ||
                txtNombre.getText().isEmpty() ||
                txtEmail.getText().isEmpty() ||
                txtTelefono.getText().isEmpty() ||
                txtTipoSangre.getText().isEmpty() ||
                dateFechaNacimiento.getValue() == null) {

            mostrarAlerta("Validación", "Complete todos los campos obligatorios", Alert.AlertType.WARNING);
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
        listaPacientes.setAll(db.getPacientes());
        tablaPacientes.refresh();
    }
}
