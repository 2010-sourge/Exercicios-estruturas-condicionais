package exercicio.java;

public class Exercicio29 {
    static void main() {
        double imc = 23.5;
        String resultado;

        if (imc < 18.5) {
            resultado = "Abaixo do peso";
        } else if (imc <= 24.9) {
            resultado = "Peso normal";
        } else if (imc <= 29.9) {
            resultado = "Sobrepeso";
        } else {
            resultado = "Obesidade";
        }

        System.out.println(resultado);
    }
}
