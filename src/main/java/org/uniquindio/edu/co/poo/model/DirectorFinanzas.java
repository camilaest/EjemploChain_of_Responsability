package org.uniquindio.edu.co.poo.model;

public class DirectorFinanzas extends Aprobador{
    @Override
    public void aprobarSolicitud(double monto) {
        if (monto <= 50000) {
            System.out.println("Aprobado por el director de finanzas.");
        } else if (aprobadorSiguiente != null) {
            aprobadorSiguiente.aprobarSolicitud(monto);
        }
    }
}
