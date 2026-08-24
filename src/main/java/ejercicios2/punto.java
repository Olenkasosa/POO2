/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios2;

/**
 *
 * @author WILMER
 */
public class punto {
 
    private double x;
    private double y;

    // Constructor vacío
    public punto() {
    this.x = 0;
    this.y = 0;
    }

    // Constructor con parámetros
    public punto(double x, double y) {
    this.x = x;
    this.y = y;
    }

    // Getters
    public double getX() {
    return x;
    }

    public double getY() {
    return y;
    }

    // Setters
    public void setX(double x) {
    this.x = x;
    }

    public void setY(double y) {
    this.y = y;
    }

    // Distancia al origen
    public double calcularDistancia() {
        return calcularDistancia(new punto(0,0));
    }

    // Distancia entre dos puntos
    public double calcularDistancia(punto otro) {

    return Math.sqrt(
    Math.pow(otro.x - this.x,2) +
    Math.pow(otro.y - this.y,2)
        );
    }

    @Override
    public String toString() {
    return "El punto tiene las siguientes coordenadas: "
                + x + "," + y;
    }

}

