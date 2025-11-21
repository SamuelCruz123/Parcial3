package org.uniquindio.edu.co.poo.parcial3.Model;

public class EstrategiaPrecioEspecialidad implements PrecioStrategy {

    @Override
    public double calcularPrecio(Medico medico) {

        String especialidad = medico.getEspecialidad();
        double precio;

        switch (especialidad) {
            case "Cardiología":
                precio = 80000;
                break;

            case "Pediatría":
                precio = 50000;
                break;

            case "Dermatología":
                precio = 60000;
                break;

            case "Neurología":
                precio = 100000;
                break;

            case "Oncología":
                precio = 90000;
                break;

            default:
                precio = 40000;
                break;
        }

        return precio;
    }
}

