package org.uniquindio.edu.co.poo.parcial3.Model;

import java.time.LocalDate;

public class Medico extends Persona {

    private String especialidad;
    private String licencia;
    private String consultorio;

    // Constructor privado para Builder
    private Medico(Builder builder) {
        super(builder.id, builder.nombre, builder.email, builder.telefono, builder.fechaNacimiento);
        this.especialidad = builder.especialidad;
        this.licencia = builder.licencia;
        this.consultorio = builder.consultorio;
    }

    public String getEspecialidad() {
        return especialidad;
    }


    // Builder
    public static class Builder {

        // Atributos de Persona
        private String id;
        private String nombre;
        private String email;
        private String telefono;
        private LocalDate fechaNacimiento;
        private String licencia;
        private String consultorio;


        private String especialidad;


        public Builder id(String id) {
            this.id = id;
            return this;
        }

        public Builder nombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public Builder fechaNacimiento(LocalDate fecha) {
            this.fechaNacimiento = fecha;
            return this;
        }

        public Builder especialidad(String especialidad) {
            this.especialidad = especialidad;
            return this;
        }

        public Medico build() {
            return new Medico(this);
        }

        public Builder licencia(String licencia) {
            this.licencia = licencia;
            return this;
        }

        public Builder consultorio(String consultorio) {
            this.consultorio = consultorio;
            return this;
        }



    }

    public String getTelefono() {
        return telefono;
    }

    public String getNombre() {
        return nombre;
    }


    public void setLicencia(String licencia) {
        this.licencia = licencia;
    }

    public void setConsultorio(String consultorio) {
        this.consultorio = consultorio;
    }

    @Override
    public void setEmail(String email) {
        super.setEmail(email);
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public String getConsultorio() {
        return consultorio;
    }


    public String getEmail() {
        return email;
    }

    public String getId() {
        return id;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getLicencia() {
        return licencia;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Médico: " + nombre + " | Especialidad: " + especialidad);
    }

    @Override
    public String toString() {
        return nombre;
    }
}
