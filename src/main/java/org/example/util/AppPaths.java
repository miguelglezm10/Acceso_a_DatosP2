package org.example.util;

import java.nio.file.Path;

public class AppPaths {


    public static final Path DATA_DIR = Path.of("data");

    public static final Path VIDEOJUEGOS_XML = DATA_DIR.resolve("videojuegos.xml");

    private AppPaths(){

    }


}