package org.uniquindio.edu.co.poo.model;

public class DirectorGeneral extends Aprobador {

    @Override
    public void aprobarSolicitud(double monto) {
        System.out.println("Aprobado por el Director General.");
    }
}

