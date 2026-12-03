package exercicio.java;

public class Exercicio21 {
    static void main() {
        byte idade = 10;
        String resultado;

        if (idade <= 12) {
            resultado = "Criança";
        }else if (idade <=  17) {
            resultado = " Adolescente";
        }else if (idade <= 59) {
            resultado = "Adulto";
        }else{
            resultado = "Idoso";
        }
        System.out.println(resultado);
    }
}
