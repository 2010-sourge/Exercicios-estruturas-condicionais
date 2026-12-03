package exercicio.java;

public class Exercicio23 {
    static void main() {
        short salario = 3000;
        String resultado;
        
        if (salario > 7000) {
            resultado = "Salario otimo";
        }else if (salario >= 3001) {
            resultado = "Salario bom";
        } else if (salario >= 1501) {
            resultado = "Salario medio";
        }else{
            resultado = "Salario baixo";

    }
        System.out.println(resultado);
    }
}
