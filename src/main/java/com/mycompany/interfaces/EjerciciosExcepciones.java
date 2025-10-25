/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.interfaces;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;




/**
 *
 * @author nidia
 */
public class EjerciciosExcepciones {
    
    // 1. División segura
    public static void divisionSegura() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Introduce el numerador: ");
            int numerador = sc.nextInt();
            System.out.print("Introduce el denominador: ");
            int denominador = sc.nextInt();

            int resultado = numerador / denominador;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error: División por cero no permitida.");
        }
    }
    

 // 2. Conversión de cadena a número
    public static void conversionCadenaANumero() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero: ");
        String input = sc.nextLine();

        try {
            int numero = Integer.parseInt(input);
            System.out.println("Número válido: " + numero);
        } catch (NumberFormatException e) {
            System.out.println("Error: Entrada no es un número válido.");
        }
    }
    
// 3. Lectura de archivo con manejo de FileNotFoundException
    public static void lecturaArchivo(String rutaArchivo) throws IOException {
        BufferedReader reader = null;
        try {
            reader = new BufferedReader(new FileReader(rutaArchivo));
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: Archivo no encontrado.");
        } catch (IOException e) {
            System.out.println("Error al leer el archivo.");
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException e) {
                System.out.println("Error al cerrar el archivo.");
            }
        }
    }
    
// 4. Método que lanza excepción personalizada EdadInvalidaException
    public static void verificarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("Edad inválida: " + edad);
        } else {
            System.out.println("Edad válida: " + edad);
        }
    }
    
 // 5. Try-with-resources para lectura de archivo
    public static void lecturaArchivoTryWithResources(String rutaArchivo) {
        try (BufferedReader reader = new BufferedReader(new FileReader(rutaArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error leyendo el archivo: " + e.getMessage());
        }
        
    }
    
} 
    


