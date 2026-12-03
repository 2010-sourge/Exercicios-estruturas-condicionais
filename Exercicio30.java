package exercicio.java;

public class Exercicio30 {
    static void main() {

        int tipoCliente = 3;
        double valorCompra = 200.00;
        double desconto;
        double valorFinal;

        if (tipoCliente == 1) {
            desconto = 0;
        } else if (tipoCliente == 2) {
            desconto = 0.05;
        } else if (tipoCliente == 3) {
            desconto = 0.10;
        } else if (tipoCliente == 4) {
            desconto = 0.15;
        } else {
            desconto = 0;
            System.out.println("Tipo de cliente inválido.");
        }

        valorFinal = valorCompra - (valorCompra * desconto);

        System.out.println("Valor da compra: R$ " + valorCompra);
        System.out.println("Valor final com desconto: R$ " + valorFinal);
    }
}


