package figuras;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        Figura c = new Circulo(5);
        Figura r = new Rectangulo(4, 6);
        Figura t = new Triangulo(4, 3);

        CalculadoraDeAreas calc = new CalculadoraDeAreas();

        double total = calc.calcularTotal(Arrays.asList(c, r, t));

        System.out.println("AREA TOTAL = " + total);
    }
}
