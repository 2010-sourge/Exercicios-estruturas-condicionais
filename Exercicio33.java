package exercicio.java;

public class Exercicio33 {
    static void main() {
        double saldo = 500.00;
        double valorProduto = 300.00;

        String resultado = (saldo >= valorProduto)
                ? "Compra aprovada"
                : "Saldo insuficiente";

        System.out.println(resultado);
    }
}
