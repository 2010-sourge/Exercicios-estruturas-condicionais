package exercicio.java;

public class Exercicio22 {
    static void main() {
        byte nota = 3;
        String resultado;

        if (nota >= 9) {
            resultado = "Excelenete";
        } else if (nota >= 7) {
            resultado = "Bom";
        } else if (nota >= 5) {
        resultado = "Recuperaçao";
    }else {
            resultado = "Reprovado";
        }
        System.out.println(resultado);
    }
}
