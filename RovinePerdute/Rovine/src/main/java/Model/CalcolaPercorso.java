package Model;

import java.util.ArrayList;
import java.util.Collections;

public class CalcolaPercorso {

    public CalcolaPercorso() {
    }

    public ArrayList<Integer> cercaPercorsoMigliore(int[][] matriceDistanze) {
        int numNodi = matriceDistanze.length;

        // Controllo
        if (numNodi == 0) {
            return new ArrayList<>();
        }
        int partenza = 0;  // Il campo base ha sempre id uguale a 0
        int arrivo = numNodi - 1;

        int[] distanze = new int[numNodi];
        int[] nodiPrecedenti = new int[numNodi];
        int[] numeroCitta = new int[numNodi];
        boolean[] visitati = new boolean[numNodi];

        // Metto le distanze iniziali a Infinito
        for (int i = 0; i < numNodi; i++) {
            distanze[i] = Integer.MAX_VALUE;
            nodiPrecedenti[i] = -1;
            numeroCitta[i] = Integer.MAX_VALUE;
            visitati[i] = false;
        }

        // Punto di partenza costa 0 e tocca una sola città
        distanze[partenza] = 0;
        numeroCitta[partenza] = 1;


        // Inizia Dijkstra
        for (int i = 0; i < numNodi; i++) {
            int nodoAttuale = trovaNodoMinimo(distanze, visitati);

            // Controllo per vedere se abbiamo raggiunto l'arrivo o se non ci sono più nodi che possiamo raggiungere
            if (nodoAttuale == -1 || nodoAttuale == arrivo) {
                break;
            }

            // se il nodo selezionato ha distanza MAX_VALUE è ovviamente irraggiungibile quindi ci fermiamo qui.
            if (distanze[nodoAttuale] == Integer.MAX_VALUE) {
                break;
            }

            visitati[nodoAttuale] = true;

            // Controllo i vicini del nodo nel quale sono
            for (int vicino = 0; vicino < numNodi; vicino++) {
                int costoArco = matriceDistanze[nodoAttuale][vicino];

                if (costoArco != -1 && !visitati[vicino]) {
                    int nuovaDistanza = distanze[nodoAttuale] + costoArco;
                    int nuoveCitta = numeroCitta[nodoAttuale] + 1;

                    // Spareggio (Vado ad aggiornare solo se la distanza è minore oppure se è uguale ma tocca meno città)
                    if (nuovaDistanza < distanze[vicino] ||
                            (nuovaDistanza == distanze[vicino] && nuoveCitta < numeroCitta[vicino])) {

                        distanze[vicino] = nuovaDistanza;
                        numeroCitta[vicino] = nuoveCitta;
                        nodiPrecedenti[vicino] = nodoAttuale;
                    }
                }
            }
        }

        // Ricostruisco il percorso partendo dall'arrivo
        ArrayList<Integer> percorso = new ArrayList<>();

        // Controllo importante. Se l arrivo non ha un precedente, non è stato raggiunto!
        if (nodiPrecedenti[arrivo] == -1) {
            return percorso;
        }

        int nodoCorrente = arrivo;
        while (nodoCorrente != -1) {
            percorso.add(nodoCorrente);
            nodoCorrente = nodiPrecedenti[nodoCorrente];
        }

        // Lo ribaltiamo per averlo nel senso corretto (Partenza -> Arrivo)
        Collections.reverse(percorso);

        return percorso;
    }

    // Funzione che ci aiuta a trovare il nostro percorso migliore
    private int trovaNodoMinimo(int[] distanze, boolean[] visitati) {
        int minimo = Integer.MAX_VALUE;
        int indiceMinimo = -1;

        for (int i = 0; i < distanze.length; i++) {
            if (!visitati[i] && distanze[i] <= minimo) {
                minimo = distanze[i];
                indiceMinimo = i;
            }
        }
        return indiceMinimo;
    }

    // Funziona necessaria per calcolare il carburante
    public int calcolaCarburante(int[][] matriceDistanze, ArrayList<Integer> percorso) {
        int i = 0;
        int carburante = 0;
        while (i < percorso.size() - 1) {
            carburante += matriceDistanze[percorso.get(i)][percorso.get(i + 1)];
            i++;
        }
        return carburante;
    }
}