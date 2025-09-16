/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller4;

/**
 *
 * @author Zaduke
 */
public class PruebaEstudiante {
     public static void main(String[] args) {
        Estudiante estudiante = new Estudiante();
        
        estudiante.setNombre("Juan");
        estudiante.setEdad(20);
        estudiante.setNotaPromedio(8.5);
        
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Edad: " + estudiante.getEdad());
        System.out.println("Nota Promedio: " + estudiante.getNotaPromedio());
    }
}
