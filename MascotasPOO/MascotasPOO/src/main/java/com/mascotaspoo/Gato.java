/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mascotaspoo;

/**
 *
 * @author vrodriguez
 */

// HERENCIA Gato es un Animal
public class Gato extends Animal{
    
    public Gato (String nombre, int edad, double peso){
        super(nombre, edad, peso);
    }

// POLIMORFISMO misma firma, distinto comportamiento 

 @Override
 public void  hacerSonido(){
     System.out.println(getNombre() + " dice: ¡MIAU MIAU!");
    }
 
 //METODO EXCLUSIVO de Gato
 public void ronronear(){
     System.out.println(getNombre() + "hace prrrr de lo más a gusto");
 }
 
}
