package org.uniquindio.edu.co.poo.parcial3.Model;

import java.util.ArrayList;
import java.util.List;

public class BaseDatosClinica {

    private static BaseDatosClinica instance;

    private List<Paciente> pacientes = new ArrayList<>();
    private List<Medico> medicos = new ArrayList<>();
    private List<Cita> citas = new ArrayList<>();

    private BaseDatosClinica() {}

    public static BaseDatosClinica getInstance() {
        if (instance == null) {
            instance = new BaseDatosClinica();
        }
        return instance;
    }


    public void agregarPaciente(Paciente p) {
        pacientes.add(p);
    }

    public List<Paciente> getPacientes() {
        return pacientes;
    }


    public void agregarMedico(Medico m) {
        medicos.add(m);
    }

    public List<Medico> getMedicos() {
        return medicos;
    }


    public void agregarCita(Cita c) {
        citas.add(c);
    }

    public List<Cita> getCitas() {
        return citas;
    }
}
