package org.example;

import org.example.model.Videojuego;
import org.example.repo.VideojuegosXmlDomRepository;
import org.example.repo.VideojuegosXmlSaxRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {

    static final List<Videojuego> videojuegos = new ArrayList<>();

    public static void main(String[] args) {
        VideojuegosXmlDomRepository videojuegosXml = new VideojuegosXmlDomRepository();
        videojuegos.addAll(videojuegosXml.loadAll());
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n===BIBLIOTECA DE VIDEOJUEGOS===");
            System.out.println("\n1. Guardar cambios en el XML");
            System.out.println("\n2. Modificar campo");
            System.out.println("\n3. Mostrar videojuegos");
            System.out.println("\n4. Mostrar videojuegos Sax");
            System.out.println("\n5. Salir");
            System.out.print("Elige la opción: ");

            String opcion = sc.nextLine();

            switch (opcion) {
                case "1" -> {
                    VideojuegosXmlDomRepository videojuegosXmlDomRepository = new VideojuegosXmlDomRepository();
                    videojuegosXmlDomRepository.saveAll(videojuegos);
                    System.out.println("Cambios guardados correctamente");
                }
                case "2" -> {
                    System.out.print("ID del videojuego a modificar: ");
                    String id = sc.nextLine();
                    System.out.print("Campo a modificar (nombre, empresa, genero, anyo): ");
                    String campo = sc.nextLine();
                    System.out.print("Nuevo valor: ");
                    String nuevoValor = sc.nextLine();

                    System.out.println("DEBUG → id: '" + id + "' | campo: '" + campo + "' | valor: '" + nuevoValor + "'"); // ← aquí

                    boolean encontrado = videojuegosXml.updateField(id, campo, nuevoValor);
                    if (encontrado) {
                        System.out.println("Campo actualizado correctamente");
                    } else {
                        System.out.println("No se encontró un videojuego con ese ID");
                    }
                }
                case "3" -> {

                    VideojuegosXmlDomRepository videojuegosXmlDomRepository = new VideojuegosXmlDomRepository();
                    System.out.println(videojuegosXmlDomRepository.loadAll());
                }
                case "4" ->{
                    VideojuegosXmlSaxRepository videojuegosXmlSaxRepository = new VideojuegosXmlSaxRepository();
                    System.out.println(videojuegosXmlSaxRepository.loadAll());
                }
                case "5" -> {
                    System.out.println("Hasta luego!");
                    return;
                }

                default -> System.out.println("Opción no válida.");
            }
        }
    }
}