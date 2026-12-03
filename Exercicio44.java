package exercicio.java;

public class Exercicio44 {
    static void main() {

        boolean emailCorreto = true;
        boolean senhaCorreta = true;
        boolean contaAtiva = true;

        String resultado;

        if (emailCorreto && senhaCorreta && contaAtiva) {
            resultado = "Login realizado";
        } else if (!contaAtiva) {
            resultado = "Conta bloqueada";
        } else {
            resultado = "Dados inválidos";
        }

        System.out.println(resultado);

    }
}
