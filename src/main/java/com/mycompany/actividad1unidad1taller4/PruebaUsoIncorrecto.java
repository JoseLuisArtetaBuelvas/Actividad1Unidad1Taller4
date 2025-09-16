/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller4;

/**
 *
 * @author Zaduke
 */
public class PruebaUsoIncorrecto {
    public static void main(String[] args) {
        // Esto compila pero no podemos hacer nada con los datos privados
        SinGettersSetters objeto = new SinGettersSetters("Información", 42);
        
        // No podemos acceder ni modificar los datos:
        // System.out.println(objeto.informacionImportante);  // Error
        // objeto.numeroSecreto = 100;                        // Error
        
        System.out.println("Objeto creado pero datos inaccesibles");
    }
}
