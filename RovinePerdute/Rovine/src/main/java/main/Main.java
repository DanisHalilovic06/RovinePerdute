package main;

import Model.GestioneProgramma;
import View.GestioneInterfaccia;

public class Main {
    public static void main(String[] args) {
        GestioneInterfaccia view = new GestioneInterfaccia();
        GestioneProgramma model = new GestioneProgramma(view);
        model.avviaApplicazione();
    }
}
