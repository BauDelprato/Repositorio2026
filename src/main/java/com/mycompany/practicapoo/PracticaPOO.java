
package com.mycompany.practicapoo;
import java.util.ArrayList;
import java.util.Scanner;

public class PracticaPOO {

    public static void main(String[] args) {
        
        ArrayList<Libro> libros = new ArrayList<>();
        ArrayList<Prestamo> prestamos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        
        Libro l1 = new Libro("Juego de Tronos", "G. R. R. Martin");
        Libro l2 = new Libro("1984", "Orwell");
        
        libros.add(l1);
        libros.add(l2);
        
        Usuario u1 = new Usuario("Juan");
        System.out.println("Binvenido, " + u1.getNombreUsuario());
        
        System.out.println("--- LIBROS DISPONIBLES ---");
        int c = 0; //contador auxiliar
        for (Libro l : libros) {
            c ++;
            System.out.println( c + " " + l.getNombreLibro() );
        }
        
        System.out.println("Seleccione el número del libro que quiere tomar prestado");
        int opcion = sc.nextInt(); //toma el índice en el array + 1
        if (opcion >= 1 && opcion <= libros.size()) {

            Libro seleccionado = libros.get(opcion - 1); //busca segpun el índice

            if (seleccionado.ConsultarDisponibilidad()) {
                seleccionado.prestar();
                Prestamo p1 = new Prestamo(u1, seleccionado);
                prestamos.add(p1);

                System.out.println("Libro prestado correctamente.");
            } else {
                System.out.println("Ese libro no está disponible.");
            }

        } else {
            System.out.println("Opción inválida.");
        }
        
        System.out.println("--- LIBROS DESPUÉS DEL PRÉSTAMO ---");
        c = 0; //contador auxiliar
        for (Libro l : libros) {
            c ++;
            if (l.ConsultarDisponibilidad() == true ) {
                System.out.println( c + " " + l.getNombreLibro() + " | Estado: Disponible"  );
            } else {
                System.out.println( c + " " + l.getNombreLibro() + " | Estado: NO disponible"  );
            }
            
        }
        
        System.out.println("--- PRÉSTAMOS ---"); //muestra todos los prestamos
        for (Prestamo p : prestamos) {
            p.mostrarPrestamo();
        }
        
    }
}
