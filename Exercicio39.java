package exercicio.java;

public class Exercicio39 {
    static void main() {
        double valorCompra = 200.00;

        double frete = (valorCompra >= 150) ? 0 : 20;

        System.out.println("Valor do frete: R$ " + frete);
    }
}
