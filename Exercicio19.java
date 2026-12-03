package exercicio.java;

public class Exercicio19 {
    static void main() {
        int valorCompra = 160;
        String resultado;

        if (valorCompra >= 150) {
            resultado = "Frete gratis";
        }else{
            resultado = "Frete de $20";
        }
        System.out.println(resultado);
    }
}
