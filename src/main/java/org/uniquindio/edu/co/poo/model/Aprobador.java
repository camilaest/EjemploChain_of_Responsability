package org.uniquindio.edu.co.poo.model;

public abstract class Aprobador {

    protected Aprobador aprobadorSiguiente;

    public void setAprovadorSiguiente(Aprobador aprobadorSiguiente) {
        this.aprobadorSiguiente= aprobadorSiguiente;
    }


    public abstract void aprobarSolicitud(double monto);
}
