package exercicio.java;

public class Exercicio24 {
    static void main() {
        byte temperatura = 20;
        String resultado;

        if (temperatura >= 35) {
            resultado = "Muito quente";
        } else if (temperatura >= 26) {
            resultado = "Quente";
        } else if (temperatura >= 15) {
            resultado = "Agradavel";
        } else {
            resultado = "Muito frio";



    }
        System.out.println(resultado);
    }
}
