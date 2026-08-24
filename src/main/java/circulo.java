/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author olenka
 */
public class circulo {
    private double radio = 12.5;
    private String color = "azul"; 
    
    public circulo (){
   }     
    public circulo(double radio) {
    this.radio = radio;
   }
    public circulo(double radio, String color) {
    this.radio = radio;
    this.color = color;
    }
   public double getRadio() {
        return radio;
    }
    
    public double getArea() {
        return radio * radio * Math.PI;
    }
    public void setRadio(double radio) {
    this.radio = radio;
    }
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    
    }
    public String toString() {
        
   return "circulo[radio=" + radio + ", color=" + color + ", area=" + getArea() + "]";
    }
}