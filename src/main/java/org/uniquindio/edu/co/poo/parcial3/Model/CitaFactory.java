package org.uniquindio.edu.co.poo.parcial3.Model;

import java.time.LocalDate;
import java.time.LocalTime;

public class CitaFactory {

    private PrecioStrategy precioStrategy;

    public CitaFactory(PrecioStrategy precioStrategy) {
        this.precioStrategy = precioStrategy;
    }

    public Cita crearCita(Paciente paciente, Medico medico, LocalDate fecha, LocalTime hora) {

        double precio = precioStrategy.calcularPrecio(medico);

        return new Cita(
                paciente,
                medico,
                fecha,
                hora,
                precio
        );
    }
}
