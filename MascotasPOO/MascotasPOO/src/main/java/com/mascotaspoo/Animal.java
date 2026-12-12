/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mascotaspoo;

/**
 *
 * @author vrodriguez
 */

import java.util.ArrayList;
import java.util.List;

public abstract class Animal {
    
    //ENCAPSULAMIENTO
    //Atributos privados solo accesibles dentro de la clase
    //El resto del programa debes usar metodos getter y setter
    private String nombre;
    private  int edad;
    private double peso;
    
    public  Animal(String nombre, int edad, double peso){
     this.nombre = nombre;
     this.edad = edad;
     setPeso(peso); // Usamo el setter para que valide desde el constructor
     
    }
    
    // Getters
    public String getNombre(){
        return nombre;
    }
    
     public int getEdad(){
        return edad;
     
    }
     
     public  double getPeso(){
      return peso;
     }
     
     
    // Setters con validación (protegen  el estado del objeto
     public  void setNombre (String nombre) {
      if (nombre != null && !nombre.isEmpty()) this.nombre = nombre;
     }
     
     public void setEdad (int edad){
         if (edad >= 0) this.edad = edad;
     }
     
     public void setPeso(double peso){
         if ( peso > 0){
             this.peso = peso;
         }else {
             System.out.println(" ERROR: El peso no puede ser negativo. Se asigna 1.0 por defecto");
             this.peso = 1.0;
         }
     }
     
     //ABSTRACCION
     // Metodo sin cuerpo ya que cada subclase lo va a tener que implementar
     // No sabemos como suena un animal generico pero se que hace ruido
     
     public  abstract  void hacerSonido();
     
     //Metodo concreto que las subclases va ha heredar sin reescribir
     
     public void dormir(){
         System.out.println(nombre + " esta durmiendo...zzzz");
    }
     
     //Metodo toString para imprimir la info del animal facilmente
     
     @Override
     public  String toString(){
         return getNombre() + " (Edad: " + getEdad() + " años, Peso: " + getPeso() + " Kg)";
     }
     
        // ------ Main ----
    
     public static void main(String[] args) {
         // POLIMORFISMO (referencias)
         // Variables de tipo Animal va a apuntar a los objetos Perro/Gato/Pajaro
         
         List<Animal> animales = new  ArrayList<>();
         
         animales.add(new Perro("Rocky", 3, 12.5));
         animales.add(new Gato("Michi", 2, 4.2));
         animales.add(new Pajaro("Piolin", 1, 0.5));
         animales.add(new Pez("Valdemar", 9, 0.8, "dulce"));
         animales.add(new Hamster("Cleiton", 1, 0.15, 10));
         System.out.println("---MÉTODOS EXCLUSIVOS DE CLEITON---");
         Hamster cleiton = new Hamster("Cleiton", 1, 0.15, 10);
         cleiton.correrEnRueda();
         cleiton.almacenarComida(5);     // válido: total 15.0
         cleiton.almacenarComida(-3);    // inválido: muestra error
         System.out.println("Peso almacenado: " + cleiton.getPesoAlmacenado());
         cleiton.vaciarMejillas();
         System.out.println("Peso almacenado tras vaciar: " + cleiton.getPesoAlmacenado());

         // Prueba de valor negativo en el setter
         cleiton.setPesoAlmacenado(-20);
         System.out.println("Peso almacenado tras setPesoAlmacenado(-20): " + cleiton.getPesoAlmacenado());
         
         
         System.out.println("---POLISMORFISMO Y HERENCIA ");
         for (Animal a : animales){
             System.out.println("--- Ficha: " + a.toString() + " ---");
             a.hacerSonido();  // se decide en ejecucion segun el objeto real 
             a.dormir();  // Se hereda directamente
         
         System.out.println();
         
         }
        // ENCAPSULAMIENTO (setter con validacion)
        
         System.out.println("---ENCAPSULAMIENTO EN ACCIÓN---");
         
         Animal primero = animales.get(0);
         
         System.out.println("Peso actual de " + primero.getNombre() + " : " + primero.getPeso());
         
         primero.setPeso(-10);
         
         System.out.println("Peso tras intentar poner -10 " + primero.getPeso());
         
         System.out.println("Edad actual de " + primero.getNombre() + " : " + primero.getEdad());
         
         primero.setEdad(-5); // Intento invalido el setter lo rechaza 
         
         System.out.println(" Tras setEdad(-5): " + primero.getEdad()); // sigue siendo 3
         
         primero.setEdad(4); // valido si cambia
         
         System.out.println(" Tras setEdad(4)" + primero.getEdad()); // cambia a 4
    }
}
