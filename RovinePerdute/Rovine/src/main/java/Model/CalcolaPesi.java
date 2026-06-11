package Model;

import java.util.ArrayList;
import java.util.HashMap;

public class CalcolaPesi {

    private final HashMap<Integer, Nodo> mappa;

    public CalcolaPesi(HashMap<Integer, Nodo> mappa) {
        this.mappa = mappa;
    }

    public HashMap<Integer, Nodo> getMappa() {
        return mappa;
    }

    public int[][] generaMatDelleAdiacenze(int i) {
        int size = mappa.size();
        int[][] matDelleAdiacenze = new int[size][size];

        if (i == 1) {

            for (int j = 0; j < size; j++) {
                Nodo nodoPadre = mappa.get(j);
                ArrayList<Integer> linkPadre = nodoPadre.getLinks();
                for (int k = 0; k < size; k++) {
                    if (j != k) {
                        if (linkPadre.contains(k)) {
                            Nodo nodoCollegato = mappa.get(k);
                            matDelleAdiacenze[j][k] = distanzaEuclidea(nodoPadre, nodoCollegato);
                        } else {
                            matDelleAdiacenze[j][k] = -1;
                        }
                    }

                }
            }

        } else if (i == 2) {
            for (int j = 0; j < size; j++) {
                Nodo nodoPadre = mappa.get(j);
                ArrayList<Integer> linkPadre = nodoPadre.getLinks();
                for (int k = 0; k < size; k++) {
                    if (j != k) {
                        if (linkPadre.contains(k)) {
                            Nodo nodoCollegato = mappa.get(k);
                            matDelleAdiacenze[j][k] = differenzaDiAltezza(nodoPadre, nodoCollegato);
                        } else {
                            matDelleAdiacenze[j][k] = -1;
                        }
                    }

                }
            }
        }

        return matDelleAdiacenze;
    }

    public int distanzaEuclidea(Nodo n1, Nodo n2) {
        return (int) Math.sqrt(Math.pow(n1.getX() - n2.getX(), 2) + Math.pow(n1.getY() - n2.getY(), 2));
    }

    public int differenzaDiAltezza(Nodo n1, Nodo n2) {
        return Math.abs(n1.getH() - n2.getH());
    }
}
