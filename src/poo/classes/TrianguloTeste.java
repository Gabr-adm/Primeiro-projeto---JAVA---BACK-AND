package poo.classes;

import java.util.Scanner;

public class TrianguloTeste {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Triangulo x, y;

        x = new Triangulo();

        y = new Triangulo();

        System.out.println("Digite os valores do triângulo X: ");
        x.a = entrada.nextDouble();
        x.b = entrada.nextDouble();
        x.c = entrada.nextDouble();

        System.out.println("Digite os valores do triângulo Y: ");
        y.a = entrada.nextDouble();
        y.b = entrada.nextDouble();
        y.c = entrada.nextDouble();

        double areaX = x.area();
        double areaY = y.area();

        System.out.printf("Triângulo area X: %.4f%n", areaX );
        System.out.printf("Triângulo area Y: %.4f%n", areaY );

        if (areaX > areaY){
            System.out.println("Area X é maior. ");
        } else {
            System.out.println("Area Y é maior. ");
        }
        entrada.close();
    }
}
