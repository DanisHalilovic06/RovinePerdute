package Model;

import View.*;

public class GestioneProgramma {

    private final GestioneInterfaccia gestioneInterfaccia;

    public GestioneProgramma(GestioneInterfaccia gi) {
        this.gestioneInterfaccia = gi;
    }

    public void avviaApplicazione() {
        MenuPrincipale menu = new MenuPrincipale(gestioneInterfaccia);
        menu.avviaMenu();
    }


}
