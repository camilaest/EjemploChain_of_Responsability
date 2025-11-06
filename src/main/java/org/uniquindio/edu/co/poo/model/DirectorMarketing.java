package org.uniquindio.edu.co.poo.model;

public class DirectorMarketing extends Aprobador{

    @Override
    public void aprobarSolicitud(double monto) {
        if (monto <= 10000) {
            System.out.println("Aprobado por el director de marketing.");
        } else if (aprobadorSiguiente != null) {
            aprobadorSiguiente.aprobarSolicitud(monto);
        }
    }
}
