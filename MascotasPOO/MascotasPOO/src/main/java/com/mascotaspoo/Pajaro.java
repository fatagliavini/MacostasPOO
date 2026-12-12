/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mascotaspoo;

/**
 *
 * @author vrodriguez
 */
// HERENCIA Pajaro es un Animal
public class Pajaro extends Animal{
    
    public Pajaro (String nombre, int edad, double peso){
        super(nombre, edad, peso);
    }

// POLIMORFISMO misma firma, distinto comportamiento 

 @Override
 public void  hacerSonido(){
     System.out.println(getNombre() + " dice: ¡PIO PIO!");
    }
 
 //SOBRESCRITURA: cambiamos el comportamiento del metodo dormir del padre
  @Override
  public void dormir(){
      System.out.println(getNombre() + " Duerme muy agusto en su nido...");
  }
  
  //METODO EXCLUSIVO
  public void volar(){
      System.out.println(getNombre() + " Está volando muy feliz por los aires");
  }
}
