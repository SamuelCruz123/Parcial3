package org.uniquindio.edu.co.poo.parcial3.ViewController;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import org.uniquindio.edu.co.poo.parcial3.Model.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;


public class CitasController {

    @FXML
    private TableView<Cita> tablaCitas;
    @FXML
    private TableColumn<Cita, String> colPaciente, colMedico;
    @FXML
    private TableColumn<Cita, LocalDate> colFecha;
    @FXML
    private TableColumn<Cita, LocalTime> colHora;
    @FXML
    private TableColumn<Cita, Double> colPrecio;

    @FXML
    private ComboBox<Paciente> comboPacientes;
    @FXML
    private ComboBox<Medico> comboMedicos;
    @FXML
    private DatePicker dateFecha;

    @FXML
    private TextField txtHora;
    @FXML
    private Button btnCrear, btnEditar, btnEliminar, btnLimpiar;

    private ObservableList<Cita> listaCitas;
    private BaseDatosClinica db;

    private PrecioStrategy precioStrategy;
    private CitaFactory citaFactory;

    @FXML
    public void initialize() {
        db = BaseDatosClinica.getInstance();

        precioStrategy = new EstrategiaPrecioEspecialidad();
        citaFactory = new CitaFactory(precioStrategy);

        configurarTabla();
        cargarListas();
        configurarEventos();

        // PARA QUE EL COMBO MUESTRE EL NOMBRE
        comboPacientes.setCellFactory(lv -> new ListCell<Paciente>() {
            @Override
            protected void updateItem(Paciente item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNombre());
            }
        });
        comboPacientes.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Paciente item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNombre());
            }
        });

        comboMedicos.setCellFactory(lv -> new ListCell<Medico>() {
            @Override
            protected void updateItem(Medico item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNombre());
            }
        });
        comboMedicos.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Medico item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? "" : item.getNombre());
            }
        });
    }

    private void configurarTabla() {
        colPaciente.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getPaciente().getNombre())
        );

        colMedico.setCellValueFactory(c ->
                new javafx.beans.property.SimpleStringProperty(c.getValue().getMedico().getNombre())
        );

        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colHora.setCellValueFactory(new PropertyValueFactory<>("hora"));

        colHora.setCellFactory(col -> new TableCell<>() {
            private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm a");

            @Override
            protected void updateItem(LocalTime item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item.format(formatter));
                }
            }
        });
        colPrecio.setCellValueFactory(new PropertyValueFactory<>("precio"));

        listaCitas = FXCollections.observableArrayList(db.getCitas());
        tablaCitas.setItems(listaCitas);

        tablaCitas.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldSel, newSel) -> mostrarDetallesCita(newSel)
        );
    }

    private void cargarListas() {
        comboPacientes.setItems(FXCollections.observableArrayList(db.getPacientes()));
        comboMedicos.setItems(FXCollections.observableArrayList(db.getMedicos()));
    }

    private void configurarEventos() {
        btnCrear.setOnAction(e -> crearCita());
        btnEditar.setOnAction(e -> editarCita());
        btnEliminar.setOnAction(e -> eliminarCita());
        btnLimpiar.setOnAction(e -> limpiarCampos());
    }

    // ==================================================
    //                 CREAR CITA
    // ==================================================
    private void crearCita() {
        if (!validarCampos()) return;

        try {
            Medico medico = comboMedicos.getValue();
            Paciente paciente = comboPacientes.getValue();

            LocalDate fecha = dateFecha.getValue();
            LocalTime hora = parseHora(txtHora.getText());
            if (hora == null) return;

            Cita nueva = citaFactory.crearCita(
                    paciente,
                    medico,
                    fecha,
                    hora
            );

            db.agregarCita(nueva);
            listaCitas.add(nueva);

            limpiarCampos();
            mostrarAlerta("Éxito", "Cita creada correctamente", Alert.AlertType.INFORMATION);

        } catch (IllegalArgumentException e) {
            // Error de formato de hora
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            mostrarAlerta("Error", "Error al crear cita: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    // ==================================================
    //                  EDITAR CITA
    // ==================================================
    private void editarCita() {
        Cita seleccionada = tablaCitas.getSelectionModel().getSelectedItem();

        if (seleccionada == null) {
            mostrarAlerta("Advertencia", "Seleccione una cita para editar", Alert.AlertType.WARNING);
            return;
        }

        try {
            Medico medico = comboMedicos.getValue();

            seleccionada.setPaciente(comboPacientes.getValue());
            seleccionada.setMedico(medico);
            seleccionada.setFecha(dateFecha.getValue());

            LocalTime hora = parseHora(txtHora.getText());
            if (hora == null) return;

            seleccionada.setHora(hora);

            double nuevoPrecio = precioStrategy.calcularPrecio(medico);
            seleccionada.setPrecio(nuevoPrecio);

            tablaCitas.refresh();
            mostrarAlerta("Éxito", "Cita editada correctamente", Alert.AlertType.INFORMATION);

        } catch (IllegalArgumentException e) {
            mostrarAlerta("Error", e.getMessage(), Alert.AlertType.ERROR);
        } catch (Exception e) {
            mostrarAlerta("Error", "Error al editar cita: " + e.getMessage(), Alert.AlertType.ERROR);
        }
    }


    private void eliminarCita() {
        Cita seleccionada = tablaCitas.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            mostrarAlerta("Advertencia", "Seleccione una cita para eliminar", Alert.AlertType.WARNING);
            return;
        }

        if (new Alert(Alert.AlertType.CONFIRMATION, "¿Eliminar cita?", ButtonType.OK, ButtonType.CANCEL)
                .showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {

            db.getCitas().remove(seleccionada);
            listaCitas.remove(seleccionada);
            limpiarCampos();
            mostrarAlerta("Éxito", "Cita eliminada.", Alert.AlertType.INFORMATION);
        }
    }

    private void mostrarDetallesCita(Cita c) {
        if (c == null) return;

        comboPacientes.setValue(c.getPaciente());
        comboMedicos.setValue(c.getMedico());
        dateFecha.setValue(c.getFecha());
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("hh:mm a");
        txtHora.setText(c.getHora().format(fmt));
    }

    private void limpiarCampos() {
        comboPacientes.setValue(null);
        comboMedicos.setValue(null);
        dateFecha.setValue(null);
        txtHora.clear();
        tablaCitas.getSelectionModel().clearSelection();
    }

    private boolean validarCampos() {
        if (comboPacientes.getValue() == null ||
                comboMedicos.getValue() == null ||
                dateFecha.getValue() == null ||
                txtHora.getText().trim().isEmpty()) {

            mostrarAlerta("Validación", "Todos los campos son obligatorios", Alert.AlertType.WARNING);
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
        listaCitas.setAll(db.getCitas());
        tablaCitas.refresh();
    }

    private LocalTime parseHora(String textoHora) {
        try {
            if (textoHora == null || textoHora.trim().isEmpty()) {
                throw new IllegalArgumentException("La hora no puede estar vacía.");
            }

            // 1. Normalizar texto:
            // - pasar a upper
            // - quitar NBSP y espacios invisibles
            // - reemplazar tab, saltos, etc.
            String normalizado = textoHora
                    .toUpperCase()
                    .replace("\u00A0", " ")  // ← NBSP invisible
                    .replaceAll("\\s+", " ") // ← unificar espacios
                    .trim();

            // 2. Si termina en AM/PM, asegurar formato con espacio
            if (normalizado.endsWith("AM") || normalizado.endsWith("PM")) {
                String sufijo = normalizado.substring(normalizado.length() - 2);
                String hora = normalizado.substring(0, normalizado.length() - 2).trim();
                normalizado = hora + " " + sufijo;
            }

            // 3. Formato válido: 7:00 AM o 07:00 AM
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("h:mm a", Locale.US);

            return LocalTime.parse(normalizado, formatter);

        } catch (Exception e) {
            mostrarAlerta("Error", "Formato de hora incorrecto. Use hh:mm AM/PM. Ej: 07:00 AM",
                    Alert.AlertType.ERROR);

            return null;

        }

    }
}
