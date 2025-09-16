/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.actividad1unidad1taller4;

/**
 *
 * @author Zaduke
 */
public class PruebaCoche {
     public static void main(String[] args) {
        Coche coche = new Coche();
        
        // Esto causará errores de compilación:
        // coche.marca = "Toyota";           // Error
        // coche.modelo = "Corolla";         // Error
        // coche.velocidadMaxima = 180;      // Error
        
        // Forma correcta usando métodos:
        coche.setMarca("Toyota");
        coche.setModelo("Corolla");
        coche.setVelocidadMaxima(180);
        
        coche.acelerar(20);
        
        System.out.println("Marca: " + coche.getMarca());
        System.out.println("Modelo: " + coche.getModelo());
        System.out.println("Velocidad Máxima: " + coche.getVelocidadMaxima());
    }
}
