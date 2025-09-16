/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.actividad1unidad1taller4;

/**
 *
 * @author Zaduke
 */
public class Actividad1Unidad1Taller4 {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: CLASE ESTUDIANTE ===");
        Estudiante estudiante = new Estudiante();
        
        estudiante.setNombre("Juan");
        estudiante.setEdad(20);
        estudiante.setNotaPromedio(8.5);
        
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Edad: " + estudiante.getEdad());
        System.out.println("Nota Promedio: " + estudiante.getNotaPromedio());
        
        System.out.println("\n=== EJERCICIO 2: CLASE COCHE ===");
        Coche coche = new Coche();
        
        // Acceso correcto usando métodos:
        coche.setMarca("Toyota");
        coche.setModelo("Corolla");
        coche.setVelocidadMaxima(180);
        
        coche.acelerar(20);
        
        System.out.println("Marca: " + coche.getMarca());
        System.out.println("Modelo: " + coche.getModelo());
        System.out.println("Velocidad Máxima: " + coche.getVelocidadMaxima());
        
        System.out.println("\n=== EJERCICIO 3: USO INCORRECTO ===");
        ClasePrivada objeto1 = new ClasePrivada("Dato secreto");
        SinGettersSetters objeto2 = new SinGettersSetters("Información", 42);
        
        System.out.println("Objetos creados pero datos privados inaccesibles");
        System.out.println("Si intentaras acceder directamente a las propiedades privadas, obtendrías errores de compilación");
    }
}
