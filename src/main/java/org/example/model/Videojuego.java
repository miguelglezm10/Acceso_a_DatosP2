package org.example.model;

import java.util.Objects;

public class Videojuego {
    private String id;
    private String nombre;
    private String empresa;
    private String genero;
    private int anyo;




    public Videojuego(String id, String nombre, String empresa, String genero, int anyo) {
        this.id = id;
        this.nombre = nombre;
        this.empresa = empresa;
        this.genero = genero;
        this.anyo = anyo;
    }

    public Videojuego() {
        // Constructor vacío
    }

    public String getId() { return id; }

    public void setId(String id) { this.id = id; }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAnyo() {
        return anyo;
    }

    public void setAnyo(int anyo) {
        this.anyo = anyo;
    }

    @Override
    public String toString() {
        return "Videojuego= (id="+ id + ", Nombre= " + nombre +
                ", Empresa= " + empresa + ", Género= " + genero + ", Año= " + anyo + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // mismo objeto

        if (o == null || getClass() != o.getClass()) return false;

        Videojuego v = (Videojuego) o;

        return  id.equalsIgnoreCase(v.id) &&
                nombre.equalsIgnoreCase(v.nombre) &&
                empresa.equalsIgnoreCase(v.empresa) &&
                genero.equalsIgnoreCase(v.genero) &&
                anyo == v.anyo;
    }
    public int hastCode(){
        return Objects.hash(id);
    }
}