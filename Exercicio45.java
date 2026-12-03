package exercicio.java;

public class Exercicio45 {
    static void main() {
        double valorCompra = 400.00;
        double porcentagemDesconto;
        double valorDesconto;
        double valorFinal;

        if (valorCompra <= 100) {
            porcentagemDesconto = 0;
        } else if (valorCompra <= 300) {
            porcentagemDesconto = 5;
        } else if (valorCompra <= 500) {
            porcentagemDesconto = 10;
        } else {
            porcentagemDesconto = 15;
        }

        valorDesconto = valorCompra * (porcentagemDesconto / 100);
        valorFinal = valorCompra - valorDesconto;

        System.out.println("Valor original: R$ " + valorCompra);
        System.out.println("Desconto: " + porcentagemDesconto + "%");
        System.out.println("Valor do desconto: R$ " + valorDesconto);
        System.out.println("Valor final: R$ " + valorFinal);
    }
}
