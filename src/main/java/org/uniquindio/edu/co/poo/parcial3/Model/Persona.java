package org.uniquindio.edu.co.poo.parcial3.Model;
import java.time.LocalDate;

public abstract class Persona {
    protected String id;
    protected String nombre;
    protected String email;
    protected String telefono;
    protected LocalDate fechaNacimiento;

    public Persona(String id, String nombre, String email, String telefono, LocalDate fechaNacimiento){
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.fechaNacimiento = fechaNacimiento;
    }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public abstract void mostrarInformacion();
}
