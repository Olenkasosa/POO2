/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios2;

/**
 *
 * @author WILMER
 */
    public abstract class Figurageometrica {
  
    private String nombre;

    public Figurageometrica() {
    }

    public Figurageometrica(String nombre) {
    this.nombre = nombre;
    }

    public String getNombre() {
    return nombre;
    }

    public void setNombre(String nombre) {
    this.nombre = nombre;
    }

    // Métodos abstractos

    public abstract double calcularArea();

    public abstract boolean esRegular();
    
}

