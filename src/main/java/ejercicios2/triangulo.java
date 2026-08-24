/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios2;

/**
 *
 * @author WILMER
 */
public class triangulo extends Figurageometrica {

    private punto punto1;
    private punto punto2;
    private punto punto3;

    public triangulo() {
    super();
    }

    public triangulo(String nombre,
    punto p1,
    punto p2,
    punto p3) {

    super(nombre);

    this.punto1 = p1;
    this.punto2 = p2;
    this.punto3 = p3;
    }

    public punto getPunto1() {
    return punto1;
    }

    public punto getPunto2() {
    return punto2;
    }

    public punto getPunto3() {
    return punto3;
    }

    public void setPunto1(punto punto1) {
    this.punto1 = punto1;
    }

    public void setPunto2(punto punto2) {
    this.punto2 = punto2;
    }

    public void setPunto3(punto punto3) {
    this.punto3 = punto3;
    }

    @Override
    public double calcularArea() {

    double x1 = punto1.getX();
    double y1 = punto1.getY();

    double x2 = punto2.getX();
    double y2 = punto2.getY();

    double x3 = punto3.getX();
    double y3 = punto3.getY();

    return Math.abs(
    x1*(y2-y3)+
    x2*(y3-y1)+
    x3*(y1-y2)
        )/2;
    }

    @Override
    public boolean esRegular() {

        double a = punto1.calcularDistancia(punto2);
        double b = punto2.calcularDistancia(punto3);
        double c = punto3.calcularDistancia(punto1);

        return a==b && b==c;
    }

    @Override
    public String toString() {

        return "Triángulo: "
                + getNombre()
                + " tiene 3 puntos: "
                + punto1.toString()
                + ", "
                + punto2.toString()
                + ", "
                + punto3.toString();
    }

}   

