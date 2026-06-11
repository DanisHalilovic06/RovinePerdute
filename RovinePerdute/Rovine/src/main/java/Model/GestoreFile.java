package Model;

import javax.xml.stream.FactoryConfigurationError;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;

import View.GestioneInterfaccia;

public class GestoreFile {

    String path;
    GestioneInterfaccia gestioneInterfaccia;

    public GestoreFile(String path) {
        this.path = path;
        gestioneInterfaccia = new GestioneInterfaccia();
    }


    public HashMap<Integer, Nodo> getDati() {

        XMLInputFactory xmlif;
        XMLStreamReader xmlr;

        int id = 0, x = 0, y = 0, h = 0;
        String nome = "";

        ArrayList<Integer> links = new ArrayList<>();
        HashMap<Integer, Nodo> grafo = new HashMap<>();

        try (InputStream reader = GestoreFile.class.getResourceAsStream(path)) {
            if (reader == null) {
                throw new FileNotFoundException("File non trovato nelle risorse: " + path);
            }
            xmlif = XMLInputFactory.newInstance();
            xmlr = xmlif.createXMLStreamReader(reader);

            String tag;
            while (xmlr.hasNext()) {

                switch (xmlr.next()) {
                    case XMLStreamReader.START_ELEMENT:
                        tag = xmlr.getLocalName();
                        if (tag.equalsIgnoreCase("link")) {
                            links.add(Integer.parseInt(xmlr.getAttributeValue(0)));

                        } else if (tag.equalsIgnoreCase("city")) {
                            links = new ArrayList<>();
                            id = Integer.parseInt(xmlr.getAttributeValue(0));
                            nome = xmlr.getAttributeValue(1);
                            x = Integer.parseInt(xmlr.getAttributeValue(2));
                            y = Integer.parseInt(xmlr.getAttributeValue(3));
                            h = Integer.parseInt(xmlr.getAttributeValue(4));

                        }

                        break;

                    case XMLStreamReader.END_ELEMENT:
                        String tagFine = xmlr.getLocalName();

                        if (tagFine.equalsIgnoreCase("city")) {
                            Nodo nodo = new Nodo(id, x, y, h, nome, links);
                            grafo.put(id, nodo);
                        }
                        break;
                }
            }
        } catch (FactoryConfigurationError | XMLStreamException | IOException e) {
            gestioneInterfaccia.stampaMessErrore("Error in initializing the reader:");
            gestioneInterfaccia.stampaMessErrore(e.getMessage());
        }
        return grafo;

    }


}
