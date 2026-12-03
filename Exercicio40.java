package exercicio.java;

public class Exercicio40 {
    static void main() {
        double salario = 2500.00;

        double bonus = (salario < 3000) ? 500 : 200;

        System.out.println("Valor do bônus: R$ " + bonus);
    }
}
