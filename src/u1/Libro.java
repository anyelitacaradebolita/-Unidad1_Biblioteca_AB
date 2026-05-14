/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package u1;

/**
 *
 * @author Anyel
 */
public class Libro {

    // Atributos privados (encapsulación)
    private String titulo;
    private String autor;
    private Genero genero;

    private static int contadorLibros = 0;

    private final int id;

    // Constructor
    public Libro(String titulo, String autor, Genero genero) {

        this.id = contadorLibros + 1;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;

        contadorLibros++;
    }

    // Getters y Setters
    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public void mostrarInfo() {

        System.out.println("Título: " + this.titulo);
        System.out.println("Autor: " + this.autor);
        System.out.println("Género: " + this.genero);
        System.out.println("ID: " + this.id);
    }

    public static int getContadorLibros() {
        return contadorLibros;
    }
}
