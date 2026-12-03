package exercicio.java;

public class Exercicio43 {
    static void main() {
        int idade = 20;
        boolean temCarteirinhaEstudante = true;

        String resultado;

        if (idade < 12) {
            resultado = "Paga meia";
        } else if (temCarteirinhaEstudante) {
            resultado = "Paga meia";
        } else {
            resultado = "Paga inteira";
        }

        System.out.println(resultado);
    }
}
