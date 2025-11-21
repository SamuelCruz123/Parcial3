package org.uniquindio.edu.co.poo.parcial3.Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Cita{

    private Paciente paciente;
    private Medico medico;
    private LocalDate fecha;
    private LocalTime hora;
    private double precio;

    public Cita ( Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora, double precio) {
        this.paciente = paciente;
        this.medico = medico;
        this.fecha = fecha;
        this.hora = hora ;
        this.precio = precio;
    }

    public Paciente getPaciente() {
        return paciente;
    }
    public Medico getMedico() {
        return medico;
    }
    public LocalDate getFecha() {
        return fecha;
    }
    public LocalTime getHora() {
        return hora;
    }
    public double getPrecio() {
        return precio;
    }

    public void setPaciente(Paciente paciente) {
        this.paciente = paciente;
    }

    public void setMedico(Medico medico) {
        this.medico = medico;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }
    public void setHora(LocalTime hora) {
        this.hora = hora;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

}
