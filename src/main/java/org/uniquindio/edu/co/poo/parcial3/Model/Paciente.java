package org.uniquindio.edu.co.poo.parcial3.Model;

import java.time.LocalDate;

public class Paciente extends Persona {

   private String tipoSangre;

   public Paciente(String tipoSangre, String id, String nombre, String email, String telefono, LocalDate fechaNacimiento) {
      super(id, nombre, email, telefono, fechaNacimiento);
      this.tipoSangre = tipoSangre;
   }

   public String getTipoSangre() {
      return tipoSangre;
   }

   public void setTipoSangre(String tipoSangre) {
      this.tipoSangre = tipoSangre;
   }

   @Override
   public void mostrarInformacion() {
      System.out.println("Paciente: " + nombre + " | ID: " + id + " | Tipo de sangre: " + tipoSangre);
   }

   @Override
   public String toString() {
      return nombre;
   }
}
