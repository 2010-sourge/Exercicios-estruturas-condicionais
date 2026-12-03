package exercicio.java;

public class Exercicio26 {
    static void main() {

                int statusPedido = 2;
                String resultado;

                if (statusPedido == 1) {
                    resultado = "Pedido recebido";
                } else if (statusPedido == 2) {
                    resultado = "Pedido em preparação";
                } else if (statusPedido == 3) {
                    resultado = "Pedido enviado";
                } else if (statusPedido == 4) {
                    resultado = "Pedido entregue";
                } else {
                    resultado = "Status inválido";
                }

                System.out.println(resultado);

    }
}
