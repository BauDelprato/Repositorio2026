
package com.mycompany.practicapoo;


public class Prestamo {
    private Usuario usuario;
    private Libro libro;

    public Prestamo(Usuario usuario, Libro libro) {
        this.usuario = usuario;
        this.libro = libro;
    }

    public void mostrarPrestamo() {
        System.out.println(usuario.getNombreUsuario() + " tiene el libro: " + libro.getNombreLibro());
    }
}
