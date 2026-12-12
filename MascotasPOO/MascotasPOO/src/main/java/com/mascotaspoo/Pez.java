package com.mascotaspoo;

// HERENCIA: Pez es un Animal
public class Pez extends Animal {

    private String tipoAgua;

    public Pez(String nombre, int edad, double peso, String tipoAgua) {
        super(nombre, edad, peso);   // constructor del padre
        setTipoAgua(tipoAgua);       // el setter valida el valor
    }

    // Getter
    public String getTipoAgua() {
        return tipoAgua;
    }

    // Setter con validación: solo "dulce" o "salada"
    public void setTipoAgua(String tipoAgua) {
        if (tipoAgua != null
                && (tipoAgua.equalsIgnoreCase("dulce") || tipoAgua.equalsIgnoreCase("salada"))) {
            this.tipoAgua = tipoAgua.toLowerCase();
        } else {
            System.out.println(" ERROR: Tipo de agua incorrecto. Solo se permite \"dulce\" o \"salada\". Se asigna \"dulce\" por defecto");
            this.tipoAgua = "dulce";
        }
    }

    // POLIMORFISMO: implementa el método abstracto
    @Override
    public void hacerSonido() {
        System.out.println(getNombre() + " dice: ... (silencio bajo el agua)");
    }

    // SOBRESCRITURA: comportamiento propio al dormir
    @Override
    public void dormir() {
        System.out.println(getNombre() + " descansa flotando sin cerrar los ojos...");
    }

    // MÉTODOS EXCLUSIVOS de Pez
    public void nadar() {
        System.out.println(getNombre() + " está nadando en agua " + tipoAgua);
    }

    public void soltarBurbujas(int cantidad) {
        System.out.print(getNombre() + " suelta burbujas: ");
        for (int i = 0; i < cantidad; i++) {
            System.out.print("o ");
        }
        System.out.println();
    }
}