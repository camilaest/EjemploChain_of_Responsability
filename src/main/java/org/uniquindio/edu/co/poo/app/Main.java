package org.uniquindio.edu.co.poo.app;

import org.uniquindio.edu.co.poo.model.Aprobador;
import org.uniquindio.edu.co.poo.model.DirectorFinanzas;
import org.uniquindio.edu.co.poo.model.DirectorGeneral;
import org.uniquindio.edu.co.poo.model.DirectorMarketing;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Aprobador marketing = new DirectorMarketing();
        Aprobador finanzas = new DirectorFinanzas();
        Aprobador director = new DirectorGeneral();

        marketing.setAprovadorSiguiente(finanzas);
        finanzas.setAprovadorSiguiente(director);

        marketing.aprobarSolicitud(100000);
        marketing.aprobarSolicitud(50000);
        marketing.aprobarSolicitud(10000);
    }
}