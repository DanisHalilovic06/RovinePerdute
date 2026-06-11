package Model;

import View.GestioneInterfaccia;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamWriter;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.HashMap;


public class GestoreOutput {
    private final GestioneInterfaccia gestioneInterfaccia = new GestioneInterfaccia();

    public void ScriviFile(int carburanteTon, int carburanteMet, ArrayList<Integer> percorsoSquad1, ArrayList<Integer> percorsoSquad2, HashMap<Integer, Nodo> mappa) {
        XMLOutputFactory xmlof;
        XMLStreamWriter xmlw;

        String PATH = "Rovine/output/percorsi.xml"; // relativo alla root del progetto di modo da essere portable su ogni tipo di dispositivo o sistema.
        try (OutputStream writer = new FileOutputStream(PATH)) {

            xmlof = XMLOutputFactory.newInstance();
            xmlw = xmlof.createXMLStreamWriter(writer, "UTF-8");

            xmlw.writeStartDocument("UTF-8", "1.0");

            xmlw.writeStartElement("routes");

            // per il team Tonatiuh
            xmlw.writeStartElement("route");
            xmlw.writeAttribute("team", "Tonatiuh");
            xmlw.writeAttribute("cost", carburanteTon + "");
            xmlw.writeAttribute("cities", percorsoSquad1.size() + "");

            for (Integer integer : percorsoSquad1) {

                xmlw.writeEmptyElement("city");
                xmlw.writeAttribute("id", integer + "");
                xmlw.writeAttribute("name", mappa.get(integer).getNome());

            }
            xmlw.writeEndElement(); // chiudo tag route


            // per il team Metztli
            xmlw.writeStartElement("route");
            xmlw.writeAttribute("team", "Metztli");
            xmlw.writeAttribute("cost", carburanteMet + "");
            xmlw.writeAttribute("cities", percorsoSquad2.size() + "");


            for (Integer integer : percorsoSquad2) {

                xmlw.writeEmptyElement("city");
                xmlw.writeAttribute("id", integer + "");
                xmlw.writeAttribute("name", mappa.get(integer).getNome());

            }
            xmlw.writeEndElement(); // chiudo tag route

            xmlw.writeEndElement(); // chiudo il tag routes

            xmlw.writeEndDocument();
            xmlw.flush();
            xmlw.close();

        } catch (Exception e) {
            gestioneInterfaccia.stampaMessErrore("Error in initializing the writer:");
            gestioneInterfaccia.stampaMessErrore(e.getMessage());
        }

    }
}
