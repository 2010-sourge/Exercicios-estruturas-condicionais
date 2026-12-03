package exercicio.java;

public class Exercicio16 {
    static void main() {
        double valorCompra = 260;
        String resultado;

        if(valorCompra >= 200) {
            double desconto = valorCompra * 0.15;
            double valorFinal = valorCompra - desconto;
            resultado = "Valor final $" + valorFinal;
        }else{
            resultado = "Valor Original $" + valorCompra;
        }
        System.out.println(resultado);
    }
}
