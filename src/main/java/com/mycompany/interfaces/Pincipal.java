/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.interfaces;

import static com.mycompany.interfaces.EjerciciosExcepciones.conversionCadenaANumero;
import static com.mycompany.interfaces.EjerciciosExcepciones.divisionSegura;
import static com.mycompany.interfaces.EjerciciosExcepciones.lecturaArchivo;
import static com.mycompany.interfaces.EjerciciosExcepciones.lecturaArchivoTryWithResources;
import static com.mycompany.interfaces.EjerciciosExcepciones.verificarEdad;
import java.io.IOException;



/**
 *
 * @author nidia
 */

public class Pincipal {
public static void main(String[] args) throws IOException {
    System.out.println("Ejercicio 1: División segura");
        divisionSegura();

        System.out.println("\nEjercicio 2: Conversión de cadena a número");
        conversionCadenaANumero();

        System.out.println("\nEjercicio 3: Lectura de archivo");
        lecturaArchivo("archivo.txt");

        System.out.println("\nEjercicio 4: Excepción personalizada EdadInvalidaException");
        try {
            verificarEdad(25);
            verificarEdad(-5);
        } catch (EdadInvalidaException e) {
            System.out.println("Capturada excepción personalizada: " + e.getMessage());
        }

        System.out.println("\nEjercicio 5: Try-with-resources");
        lecturaArchivoTryWithResources("archivo.txt");
    }
}
 
