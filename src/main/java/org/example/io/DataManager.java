package org.example.io;

import org.example.model.Videojuego;
import org.example.util.AppPaths;

import java.io.IOException;
import java.nio.file.*;

public class DataManager {
    public static void prepararCarpetaDatos(){
        try {
            if (Files.notExists(AppPaths.DATA_DIR)) {
                Files.createDirectories(AppPaths.DATA_DIR);
                System.out.println("Creada la carpeta: " + AppPaths.DATA_DIR.toAbsolutePath());
            } else {
                System.out.println("La carpeta ya ha sido creada");
            }
        } catch (IOException e) {
            //IOException para archivos
            throw new RuntimeException("No se puede crear la carpeta de datos", e);
        }


    }

    public static void demoOperaciones(){
        Path origen = AppPaths.DATA_DIR.resolve("demo.txt");
        Path copia = AppPaths.DATA_DIR.resolve("democopia.txt");
        Path movido = AppPaths.DATA_DIR.resolve("sub").resolve("demo_movido.txt");

        try {
            Files.writeString(origen, "Hola soy Miguel y este es el fichero origen.", StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

            Files.copy(origen, copia, StandardCopyOption.REPLACE_EXISTING);

            Files.createDirectories(movido.getParent());
            Files.move(copia, movido, StandardCopyOption.REPLACE_EXISTING);

            //Borrar archivos
            /*
            Files.deleteIfExists(origen);
            Files.deleteIfExists(movido);

            //Borrar carpeta si esta vacía
            Files.deleteIfExists(movido.getParent());
            */
        } catch (IOException e)  {
            System.out.println("Error en demo de ficheros: " + e.getMessage());
        }
    }

    public static void  listarContenidoData() {
        try {
            System.out.println("Contenido de la Carpeta data: ");
            Files.list((AppPaths.DATA_DIR)).forEach(
                    path -> System.out.println(" - " + path.getFileName()));
        } catch (IOException e) {
            System.out.println("No se pudo listar la carpeta: " + e.getMessage());
        }
    }

    public static void mostrarNota(String file) {
        Path ruta = AppPaths.DATA_DIR.resolve(file + ".txt");
        if (Files.exists(ruta)) {
            try {
                String contenido = Files.readString(ruta);

                System.out.println("El contenido del archivo "+ file+ ".txt" + "es:\n ");
                System.out.println(contenido);
            } catch (IOException e) {
                System.out.println("Error al leer el archivo: " + e.getMessage());
            }
        } else {
            System.out.println("El fichero " + file + ".txt no existe.");
        }
    }
    public static void mostrarTamaño(Path path) {
        try {
            if (Files.exists(path)) {
                long size = Files.size(path);
                System.out.println("Tamaño de " + path.getFileName() + ": " + size);
            }
        }catch (IOException e) {
            System.out.println("El fichero no existe");
        }
    }
    public static void main(String args[]) {
        prepararCarpetaDatos();
        mostrarNota("demo");
        /*
        demoOperaciones();
        listarContenidoData();
        mostrarTamaño(AppPaths.DATA_DIR.resolve("demo.txt"));


        Scanner sc = new Scanner(System.in);
        System.out.println("Año: ");
        String t = sc.nextLine();

        try {
           int anyo = Integer.parseInt(t);
        }catch (NumberFormatException e){
            System.out.println("Eso no es un numero, prueba otra vez");

        }
        */

    }

}