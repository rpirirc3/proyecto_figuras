package figuras;

import java.util.List;

public class CalculadoraDeAreas {

    public double calcularTotal(List<Figura> figuras) {
        double total = 0;

        for (Figura f : figuras) {
            total += f.calcularArea();
        }

        return total;
    }
}
