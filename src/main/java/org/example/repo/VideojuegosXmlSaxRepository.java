package org.example.repo;

import org.example.model.Videojuego;
import org.example.util.AppPaths;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

import javax.xml.parsers.SAXParserFactory;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class VideojuegosXmlSaxRepository {

    public List<Videojuego> loadAll() {
        List<Videojuego> res = new ArrayList<>();

        if (Files.notExists(AppPaths.VIDEOJUEGOS_XML)) return res;

        try {
            var spf = SAXParserFactory.newInstance();
            var sax = spf.newSAXParser();

            DefaultHandler handler = new DefaultHandler() {
                private Videojuego actual;
                private StringBuilder texto = new StringBuilder();

                @Override
                public void startElement(String uri, String localName, String qName, Attributes attributes) {
                    texto.setLength(0);
                    if (qName.equals("videojuego")) {
                        actual = new Videojuego();
                        actual.setId(attributes.getValue("id"));
                    }
                }

                @Override
                public void characters(char[] ch, int start, int length) {
                    texto.append(ch, start, length);
                }

                @Override
                public void endElement(String uri, String localName, String qName) {
                    String contenido = texto.toString().trim();
                    if (actual != null) {
                        switch (qName) {
                            case "nombre"  -> actual.setNombre(contenido);
                            case "empresa" -> actual.setEmpresa(contenido);
                            case "genero"  -> actual.setGenero(contenido);
                            case "anyo"    -> {
                                try {
                                    actual.setAnyo(Integer.parseInt(contenido));
                                } catch (Exception e) {}
                            }
                            case "videojuego" -> {
                                res.add(actual);
                                actual = null;
                            }
                        }
                    }
                }
            };

            sax.parse(AppPaths.VIDEOJUEGOS_XML.toFile(), handler);

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo XML con SAX", e);
        }

        return res;
    }
}
