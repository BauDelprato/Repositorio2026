
package com.mycompany.practicapoo;


public class Libro {
    
    String NombreLibro;
    String Autor;
    boolean disponible;

    public Libro(String NombreLibro, String Autor) {
        this.NombreLibro = NombreLibro;
        this.Autor = Autor;
        this.disponible = true; //por default el libro creado está disponible
    }
    
    public boolean ConsultarDisponibilidad() {
        return disponible;
    }

    public String getNombreLibro() {
        return NombreLibro;
    }
    
    
    public void prestar() {
        disponible = false;
    }
    
    public void devolver() {
        disponible = true;
    }
}
