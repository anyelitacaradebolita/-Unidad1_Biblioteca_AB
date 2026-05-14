/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package u1;

/**
 *
 * @author Anyel
 */
public class Main {

    public static void main(String[] args) {

        Biblioteca biblioteca = new Biblioteca();

        Libro l1 = new Libro(
                "El principito",
                "Antoine de Saint-Exupéry",
                Genero.INFANTIL);

        Libro l2 = new Libro(
                "Breves respuestas a las grandes preguntas",
                "Stephen Hawking",
                Genero.CIENCIA);

        // Dos libros adicionales
        Libro l3 = new Libro(
                "Orgullo y prejuicio",
                "Jane Austen",
                Genero.ROMANCE);

        Libro l4 = new Libro(
                "Sapiens",
                "Yuval Noah Harari",
                Genero.HISTORIA);

        biblioteca.agregarLibro(l1);
        biblioteca.agregarLibro(l2);
        biblioteca.agregarLibro(l3);
        biblioteca.agregarLibro(l4);

        biblioteca.listarLibros();

        System.out.println("Libros creados: " + Libro.getContadorLibros());
    }
}
