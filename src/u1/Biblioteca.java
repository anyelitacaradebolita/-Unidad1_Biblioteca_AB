/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package u1;
    import java.util.ArrayList;
/**
 *
 * @author Anyel
 */
public class Biblioteca {

    // Composición: la biblioteca contiene libros
    private ArrayList<Libro> libros = new ArrayList<>();

    public void agregarLibro(Libro libro) {
        libros.add(libro);
    }

    public void listarLibros() {
        for (Libro l : libros) {
            l.mostrarInfo();
            System.out.println("----------------");
        }
    }
}

