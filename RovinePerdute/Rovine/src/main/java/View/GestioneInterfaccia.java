package View;

import java.util.ArrayList;

public class GestioneInterfaccia {

    // Costanti stampe video
    private static final String INPUT_MENU = Colori.VIOLA + "Inserisci una voce" + Colori.RESET;
    private static final String CURSORE = Colori.VIOLA + "-- " + Colori.RESET;
    private static final String INPUT_MAPPA = "Quale mappa desideri esplorare?";

    // Menu principale
    private static final String MENU_PRINCIPALE = Colori.BLU + " __   __  ______  _  _    _    _    _ \n" +
            "|  \\\\/  ||  ____|| \\\\ | || |  | |  / /\n" +
            "| \\\\  / || |__   |  \\\\| || |  | | /_/ \n" +
            "| |\\\\/| ||  __|  | . ` || |  | |     \n" +
            "| |  | || |____ | |\\\\  || |__| |     \n" +
            "|_|  |_|______|_|_| \\\\_| \\\\____/\n\n" + Colori.RESET +
            "1. Scegli villaggio\n" +
            "2. Info programma\n" +
            "3. Esci\n";

    //Menu mappe
    private static final String MENU_MAPPE = Colori.GIALLO + "  ---- SELEZIONA MAPPA ---- \n" + Colori.RESET +
            "1.  Mappa da 5 città\n" +
            "2.  Mappa da 12 città\n" +
            "3.  Mappa da 50 città\n" +
            "4.  Mappa da 200 città\n" +
            "5.  Mappa da 2000 città\n" +
            "6.  Mappa da 10000 città\n" +
            "7.  Torna al Menu\n";

    // Regole GENERALI
    private static final String INFORMAZIONI_GENERALI = Colori.GIALLO + "  ---- INFORMAZIONI ---- \n" + Colori.RESET +
            "1.  L'obiettivo è calcolare il percorso ottimale, ovvero quello che consuma meno carburante, per due squadre di esplorazione.\n" +
            "2.  La mappa è composta da città che sono identificate da un ID univoco, un nome, coordinate piane (X,Y) e un'altitudine (H).\n" +
            "3.  Le Rovine Perdute corrispondono sempre alla città con l'ID più alto presente sulla mappa.\n" +
            "4.  I percorsi e i sentieri che collegano le città sono a senso unico\n";

    // REGOLE VEICOLO TONATIUH
    private static final String INFORMAZIONI_VEICOLO1 = Colori.GIALLO + "  ---- VEICOLO TONATIUH (Squadra 1) ---- \n" + Colori.RESET +
            "5.  Il consumo di carburante tra due città è dato dalla distanza euclidea calcolata usando le coordinate X e Y.\n" +
            "6.  Il costo del carburante non varia in funzione dell'altitudine; il parametro H viene ignorato.\n";

    // REGOLE VEICOLO METZTIL
    private static final String INFORMAZIONI_VEICOLO2 = Colori.GIALLO + "  ---- VEICOLO METZTLI (Squadra 2) ---- \n" + Colori.RESET +
            "7.  Il consumo di carburante corrisponde alla differenza assoluta di altitudine (H) tra due città.\n" +
            "8.  Il calcolo è identico sia che il percorso sia in salita, sia che sia in discesa.\n" +
            "9.  Le coordinate spaziali piane (X e Y) non influiscono sul consumo di questo veicolo e vengono ignorate.\n";

    // REGOLE DI SPAREGGIO
    private static final String INFORMAZIONI_SPAREGGIO = Colori.GIALLO + "  ---- SPAREGGIO ---- \n" + Colori.RESET +
            "10.  Se due percorsi richiedono la stessa quantità di carburante, deve essere scelto quello che attraversa meno città.\n" +
            "11.  In caso di ulteriore parità, viene selezionato il percorso che attraversa la città con l'ID maggiore.\n";


    private static final String ERRORE_MENU = Colori.ROSSO + "Inserisci una voce valida!!" + Colori.RESET;
    private static final String MESSAGGIO_SALUTO = "Arrivederci, grazie per aver usato il programma";

    // N spazi
    private final int N_SPAZI_CONFERMA = 100;
    private final int N_SPAZI_NASCOSTI = 100;

    // Messaggi conferma
    private final String SCRITTA_CONFERMA = Colori.CIANO + "[PREMI INVIO PER CONFERMARE]" + Colori.RESET;
    private final String MESSAGGIO_CARICAMENTO = Colori.GIALLO + "Siamo in cerca del percorso migliore !!\n" + Colori.RESET;


    // Menu
    public String chiediInputMenu() {
        String str = InputUtils.chiediInput(INPUT_MENU, CURSORE);
        InputUtils.stampaSpaziNascosti(N_SPAZI_NASCOSTI);
        return str;
    }

    public String chiediInputMappa() {
        String str = InputUtils.chiediInput(INPUT_MAPPA, CURSORE);
        InputUtils.stampaSpaziNascosti(N_SPAZI_NASCOSTI);
        return str;
    }

    public void stampaMenu() {
        InputUtils.stampaStringa(MENU_PRINCIPALE);
    }

    public void stampaMessErrore(String messErrore) {
        System.out.println(Colori.ROSSO + messErrore + Colori.RESET);
    }

    public void stampaMessaggioErroreMenu() {
        InputUtils.stampaStringa(ERRORE_MENU);
        InputUtils.stampaSpaziConConferma(N_SPAZI_CONFERMA, SCRITTA_CONFERMA);
    }

    public void stampaMessaggioSaluto() {
        InputUtils.stampaStringa(MESSAGGIO_SALUTO);
    }

    public void stampaMenuMappa() {
        InputUtils.stampaStringa(MENU_MAPPE);
    }

    public void stampaMessCaricamento() {
        InputUtils.stampaStringa(MESSAGGIO_CARICAMENTO);
    }

    public void stampaRegoleGenerali() {
        InputUtils.stampaStringa(INFORMAZIONI_GENERALI);
    }

    public void stampaRegoleVeicolo1() {
        InputUtils.stampaStringa(INFORMAZIONI_VEICOLO1);
    }

    public void stampaRegoleVeicolo2() {
        InputUtils.stampaStringa(INFORMAZIONI_VEICOLO2);
    }

    public void stampaRegoleSpareggio() {
        InputUtils.stampaStringa(INFORMAZIONI_SPAREGGIO);
    }

    public void attendiConfermaLettura() {
        InputUtils.stampaSpaziConConferma(N_SPAZI_CONFERMA, SCRITTA_CONFERMA);
    }

    public void stampaPercorso(ArrayList<Integer> percorsoTonatiuh, ArrayList<Integer> percorsoMetztli, int carburanteTon, int carburanteMet) {
        InputUtils.stampaStringa("\n" + Colori.VERDE + "  ----- PERCORSI OTTIMALI TROVATI ----- " + Colori.RESET);

        InputUtils.stampaStringa(Colori.CIANO + "Il team Tonatiuh ha utilizzato " + Colori.ROSSO + carburanteTon + "L" + Colori.RESET + " di benzina tramite il percorso: " + Colori.RESET + percorsoTonatiuh.toString());
        InputUtils.stampaStringa(Colori.BLU + "Il team Metztli ha utilizzato " + Colori.ROSSO + carburanteMet + "L" + Colori.RESET + " di benzina tramite il percorso: " + Colori.RESET + percorsoMetztli.toString());

        InputUtils.stampaStringa(Colori.VERDE + "  ------------------------------------- " + Colori.RESET);
        InputUtils.stampaSpaziConConferma(N_SPAZI_CONFERMA, SCRITTA_CONFERMA);
    }
}

