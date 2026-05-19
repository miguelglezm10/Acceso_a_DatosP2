package org.example.repo;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.example.util.AppPaths;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

import org.example.model.Videojuego;

public class VideojuegosXmlDomRepository implements VideojuegosRepository{

    @Override
    public List<Videojuego> findAll() {
        return loadAll();
    }

    @Override
    public Optional<Videojuego> findById(String id) {
        return loadAll().stream()
                .filter(v -> v.getId().equals(id))
                .findFirst();
    }

    @Override
    public void add(Videojuego videojuego) {
        List<Videojuego> lista = loadAll();
        lista.add(videojuego);
        saveAll(lista);
    }

    @Override
    public boolean update(String id, String campo, String nuevoValor) {
        return updateField(id, campo, nuevoValor);
    }

    @Override
    public boolean deleteById(String id) {
        List<Videojuego> lista = loadAll();
        boolean eliminado = lista.removeIf(v -> v.getId().equals(id));
        if (eliminado) saveAll(lista);
        return eliminado;
    }

    public void saveAll(List<Videojuego> videojuegos) {
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.newDocument();

            Element root = doc.createElement("catalogo");
            doc.appendChild(root);

            for (Videojuego v : videojuegos) {
                Element juego = doc.createElement("videojuego");
                juego.setAttribute("id", v.getId());

                Element nombre = doc.createElement("nombre");
                nombre.setTextContent(v.getNombre());

                Element empresa = doc.createElement("empresa");
                empresa.setTextContent(v.getEmpresa());

                Element genero = doc.createElement("genero");
                genero.setTextContent(v.getGenero());

                Element anyo = doc.createElement("anyo");
                anyo.setTextContent(String.valueOf(v.getAnyo()));

                juego.appendChild(nombre);
                juego.appendChild(empresa);
                juego.appendChild(genero);
                juego.appendChild(anyo);
                root.appendChild(juego);
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");

            Files.createDirectories(AppPaths.DATA_DIR);
            transformer.transform(
                    new DOMSource(doc),
                    new StreamResult(AppPaths.VIDEOJUEGOS_XML.toFile())
            );

        } catch (Exception e) {
            throw new RuntimeException("Error guardando XML DOM", e);
        }
    }

    public List<Videojuego> loadAll() {
        List<Videojuego> res = new ArrayList<>();

        if (Files.notExists(AppPaths.VIDEOJUEGOS_XML)) {
            System.out.println("No hay archivo XML, se devuelve lista vacía.");
            return res;
        }

        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(AppPaths.VIDEOJUEGOS_XML.toFile());

            NodeList lista = doc.getElementsByTagName("videojuego");

            for (int i = 0; i < lista.getLength(); i++) {
                Element videojuegoEl = (Element) lista.item(i);

                String id     = videojuegoEl.getAttribute("id");
                String nombre = textoDe(videojuegoEl, "nombre");  // era getAttribute, incorrecto
                String empresa = textoDe(videojuegoEl, "empresa");
                String genero  = textoDe(videojuegoEl, "genero");
                int anyo = Integer.parseInt(
                        Objects.requireNonNull(textoDe(videojuegoEl, "anyo"))
                );

                res.add(new Videojuego(id, nombre, empresa, genero, anyo));
            }

        } catch (Exception e) {
            throw new RuntimeException("Error leyendo XML DOM", e);
        }

        return res;
    }

    public boolean updateField(String id, String campo, String nuevoValor) {
        if (Files.notExists(AppPaths.VIDEOJUEGOS_XML)) {
            System.out.println("No hay archivo XML.");
            return false;
        }

        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(AppPaths.VIDEOJUEGOS_XML.toFile());

            NodeList lista = doc.getElementsByTagName("videojuego");
            boolean encontrado = false;

            for (int i = 0; i < lista.getLength(); i++) {
                Element el = (Element) lista.item(i);

                if (el.getAttribute("id").equals(id)) {
                    NodeList campoNL = el.getElementsByTagName(campo);

                    if (campoNL.getLength() > 0) {
                        campoNL.item(0).setTextContent(nuevoValor);
                        encontrado = true;
                    } else {
                        Element nuevo = doc.createElement(campo);
                        nuevo.setTextContent(nuevoValor);
                        el.appendChild(nuevo);
                        encontrado = true;
                    }
                    break;
                }
            }

            if (!encontrado) {
                System.out.println("No se encontró videojuego con id: " + id);
                return false;
            }

            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.transform(
                    new DOMSource(doc),
                    new StreamResult(AppPaths.VIDEOJUEGOS_XML.toFile())
            );

            return true;

        } catch (Exception e) {
            throw new RuntimeException("Error actualizando XML DOM", e);
        }
    }

    private String textoDe(Element padre, String tag) {
        NodeList nl = padre.getElementsByTagName(tag);
        if (nl.getLength() > 0 && nl.item(0) != null) {
            return nl.item(0).getTextContent();
        }
        return null;
    }
}