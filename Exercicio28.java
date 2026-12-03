package exercicio.java;

public class Exercicio28 {
    static void main() {
        int plano = 2;
        String resultado;

        if (plano == 1) {
            resultado = "Plano Básico - R$ 29,90";
        } else if (plano == 2) {
            resultado = "Plano Intermediário - R$ 59,90";
        } else if (plano == 3) {
            resultado = "Plano Premium - R$ 99,90";
        } else {
            resultado = "Plano inválido";
        }

        System.out.println(resultado);

    }
}
