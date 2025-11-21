package org.uniquindio.edu.co.poo.parcial3.ViewController;


import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;

import java.io.IOException;

public class DashboardController {

    @FXML
    private TabPane tabPanePrincipal;

    @FXML
    private Tab tabPacientes;

    @FXML
    private Tab tabMedicos;

    @FXML
    private Tab tabCitas;

    // Controladores hijos
    private PacienteController pacienteController;
    private MedicoController medicoController;
    private CitasController citasController;

    // BANDERAS PARA NO RECARGAR LAS VISTAS
    private boolean pacientesCargado = false;
    private boolean medicosCargado = false;
    private boolean citasCargado = false;

    @FXML
    public void initialize() {
        configurarTabs();
        cargarVistaPacientes(); // se carga por defecto
    }

    private void configurarTabs() {

        tabPacientes.setClosable(false);
        tabMedicos.setClosable(false);
        tabCitas.setClosable(false);

        tabPacientes.setOnSelectionChanged(event -> {
            if (tabPacientes.isSelected()) {
                cargarVistaPacientes();
            }
        });

        tabMedicos.setOnSelectionChanged(event -> {
            if (tabMedicos.isSelected()) {
                cargarVistaMedicos();
            }
        });

        tabCitas.setOnSelectionChanged(event -> {
            if (tabCitas.isSelected()) {
                cargarVistaCitas();
            }
        });
    }

    private void cargarVistaPacientes() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/uniquindio/edu/co/poo/parcial3/View/Paciente.fxml")
            );
            AnchorPane view = loader.load();
            pacienteController = loader.getController();
            tabPacientes.setContent(view);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error cargando Paciente.fxml");
        }
    }

    private void cargarVistaMedicos() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/uniquindio/edu/co/poo/parcial3/View/Medico.fxml")
            );
            AnchorPane view = loader.load();
            medicoController = loader.getController();
            tabMedicos.setContent(view);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error cargando Medico.fxml");
        }
    }

    private void cargarVistaCitas() {
        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/uniquindio/edu/co/poo/parcial3/View/Citas.fxml")
            );
            AnchorPane view = loader.load();
            citasController = loader.getController();
            tabCitas.setContent(view);
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Error cargando Citas.fxml");
        }
    }


    private void mostrarError(String mensaje) {
        System.err.println(mensaje); // puedes cambiarlo por Alert
    }

    // Método para sincronizar todas las tablas de los controladores hijos
    public void actualizarDatos() {
        if (pacienteController != null) pacienteController.actualizarTabla();
        if (medicoController != null) medicoController.actualizarTabla();
        if (citasController != null) citasController.actualizarTabla();
    }
}
