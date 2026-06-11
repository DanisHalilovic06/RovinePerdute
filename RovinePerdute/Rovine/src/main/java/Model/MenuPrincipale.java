package Model;

import View.GestioneInterfaccia;

import java.util.ArrayList;

public class MenuPrincipale {

    private final GestioneInterfaccia gestioneInterfaccia;
    private final ArchivioMappe archivioMappe;
    private final CalcolaPercorso calcolaPercorso;
    private final GestoreOutput gestoreOutput;

    public MenuPrincipale(GestioneInterfaccia gi) {
        this.gestioneInterfaccia = gi;
        this.archivioMappe = new ArchivioMappe();
        gestoreOutput = new GestoreOutput();
        calcolaPercorso = new CalcolaPercorso();
    }

    public void avviaMenu() {
        String sceltaUtente = "";

        while (!sceltaUtente.equals("3")) {
            gestioneInterfaccia.stampaMenu();
            sceltaUtente = gestioneInterfaccia.chiediInputMenu();

            switch (sceltaUtente) {
                case "1": {

                    // Menu scelta file
                    gestioneInterfaccia.stampaMenuMappa();
                    String sceltaMappa = gestioneInterfaccia.chiediInputMappa();

                    if (sceltaMappa.equals("7")) {
                        break;
                    }

                    String pathMappa = archivioMappe.getMappaScelta(sceltaMappa);
                    if (pathMappa == null) {
                        gestioneInterfaccia.stampaMessaggioErroreMenu();
                    } else {
                        // scrivere la stampa
                        gestioneInterfaccia.stampaMessCaricamento();
                        GestoreFile gestoreFile = new GestoreFile(pathMappa);

                        CalcolaPesi calcolaPesi = new CalcolaPesi(gestoreFile.getDati());
                        calcolaPesi.generaMatDelleAdiacenze(1);
                        calcolaPesi.generaMatDelleAdiacenze(2);

                        // Calcolo uso carburante dijkstra
                        int[][] matriceTonatiuh = calcolaPesi.generaMatDelleAdiacenze(1);
                        int[][] matriceMetztli = calcolaPesi.generaMatDelleAdiacenze(2);

                        // Calcolo i percorsi con Dijkstra
                        ArrayList<Integer> percorsoSquad1 = calcolaPercorso.cercaPercorsoMigliore(matriceTonatiuh);
                        ArrayList<Integer> percorsoSquad2 = calcolaPercorso.cercaPercorsoMigliore(matriceMetztli);

                        // Calcolo il carburante utilizzato
                        int carburanteTon = calcolaPercorso.calcolaCarburante(matriceTonatiuh, percorsoSquad1);
                        int carburanteMet = calcolaPercorso.calcolaCarburante(matriceMetztli, percorsoSquad2);

                        // Stampa
                        gestioneInterfaccia.stampaPercorso(percorsoSquad1, percorsoSquad2, carburanteTon, carburanteMet);
                        gestoreOutput.ScriviFile(carburanteTon, carburanteMet, percorsoSquad1, percorsoSquad2, calcolaPesi.getMappa());

                    }
                    break;
                }
                case "2": {
                    // Info programma
                    gestioneInterfaccia.stampaRegoleGenerali();
                    gestioneInterfaccia.stampaRegoleVeicolo1();
                    gestioneInterfaccia.stampaRegoleVeicolo2();
                    gestioneInterfaccia.stampaRegoleSpareggio();

                    gestioneInterfaccia.attendiConfermaLettura();
                    break;
                }
                case "3": {
                    gestioneInterfaccia.stampaMessaggioSaluto();
                    break;
                }
                default: {
                    gestioneInterfaccia.stampaMessaggioErroreMenu();
                    break;
                }
            }

        }

    }

}
