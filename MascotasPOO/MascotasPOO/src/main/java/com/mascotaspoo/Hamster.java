package com.mascotaspoo;

// HERENCIA: Hamster es un Animal
public class Hamster extends Animal {

    private double pesoAlmacenado; // gramos de comida en las mejillas

    public Hamster(String nombre, int edad, double peso, double pesoAlmacenado) {
        super(nombre, edad, peso);          // constructor del padre
        setPesoAlmacenado(pesoAlmacenado);  // el setter valida el valor
    }

    // Getter
    public double getPesoAlmacenado() {
        return pesoAlmacenado;
    }

    // Setter con validación: no puede ser negativo
    public void setPesoAlmacenado(double pesoAlmacenado) {
        if (pesoAlmacenado >= 0) {
            this.pesoAlmacenado = pesoAlmacenado;
        } else {
            System.out.println(" ERROR: El peso almacenado no puede ser negativo. Se asigna 0.0 por defecto");
            this.pesoAlmacenado = 0.0;
        }
    }

    // POLIMORFISMO: implementa el método abstracto
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ¡Squeak squeak!");
    }

    // SOBRESCRITURA: comportamiento nocturno
    @Override
    public void dormir() {
        System.out.println(getNombre() + " duerme de día... ¡pero por la noche no para!");
    }

    // MÉTODOS EXCLUSIVOS de Hamster
    public void correrEnRueda() {
        System.out.println(getNombre() + " está corriendo en su rueda");
    }

    public void almacenarComida(double gramos) {
        if (gramos > 0) {
            pesoAlmacenado += gramos;
            System.out.println(getNombre() + " almacena " + gramos + " g. Total en las mejillas: " + pesoAlmacenado + " g");
        } else {
            System.out.println(" ERROR: La cantidad debe ser mayor que cero. No se modifica la comida almacenada");
        }
    }

    public void vaciarMejillas() {
        pesoAlmacenado = 0.0;
        System.out.println(getNombre() + " se ha comido la comida almacenada. Mejillas vacías (0.0 g)");
    }
}