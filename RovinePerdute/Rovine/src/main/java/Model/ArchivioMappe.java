package Model;


public class ArchivioMappe {

    // Metodo che andrà a prendere il numero scelto e andrà a restituire la corrispondente path

    public String getMappaScelta(String scelta) {
        return switch (scelta) {
            case "1" -> "/mappe/PgAr_Map_5.xml";
            case "2" -> "/mappe/PgAr_Map_12.xml";
            case "3" -> "/mappe/PgAr_Map_50.xml";
            case "4" -> "/mappe/PgAr_Map_200.xml";
            case "5" -> "/mappe/PgAr_Map_2000.xml";
            case "6" -> "/mappe/PgAr_Map_10000.xml";
            default -> null;
        };
    }

}
