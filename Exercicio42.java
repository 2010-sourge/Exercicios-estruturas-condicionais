package exercicio.java;

public class Exercicio42 {
    static void main() {

        double saldo = 100.00;
        double valorProduto = 150.00;
        boolean clienteVip = true;

        String resultado;

        if (saldo >= valorProduto) {
            resultado = "Compra aprovada";
        } else if (clienteVip) {
            resultado = "Compra aprovada pelo crédito VIP";
        } else {
            resultado = "Compra recusada";
        }

        System.out.println(resultado);
    }
}
