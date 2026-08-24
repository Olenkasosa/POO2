/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author olenka
 */
    public class circulotest {
    public static void main(String[] args) {
      //constructor por defecto  
     circulo c1 = new circulo();
     System.out.println("círculo 1");   
     System.out.println("Radio: " + c1.getRadio());
     System.out.println("Área: " + c1.getArea());
     System.out.println("Color: " + c1.getColor());
     
     c1.setRadio(20.0);
     c1.setColor("verde");

    System.out.println("Después de modificar:");
    System.out.println("Nuevo radio: " + c1.getRadio());
    System.out.println("Nueva área: " + c1.getArea());
    System.out.println("Nuevo color: " + c1.getColor());
     
     
    circulo c2 = new circulo (6.55, "rojo");

    System.out.println("Círculo 2");
    System.out.println("Radio: " + c2.getRadio());
    System.out.println("Área: " + c2.getArea());
    System.out.println("Color: " + c2.getColor());
    }   
}
