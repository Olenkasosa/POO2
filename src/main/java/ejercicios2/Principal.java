/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios2;

/**
 *
 * @author WILMER
 */
public class Principal {
  public static void main(String[] args) {

    punto p1 = new punto(0,0);
    punto p2 = new punto(4,0);
    punto p3 = new punto(0,3);

    triangulo t = new triangulo(
                "Mi Triángulo",
                p1,
                p2,
                p3);

    SuperficiePlana s = new SuperficiePlana();

    System.out.println(t);

    System.out.println("Área: "
                + s.obtenerArea(t));

    System.out.println("¿Es regular? "
                + t.esRegular());

    }
  
}
