package poo.classes;

public class Triangulo {

    public double a;
    public double b;
    public double c;

    public double area () {
        // Fórmula de Herão: p é o semiperímetro
        double p = (a + b + c) / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
}
