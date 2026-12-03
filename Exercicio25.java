package exercicio.java;

public class Exercicio25 {
    static void main() {
        short xp = 8000;
        String resultado;

        if (xp >= 10000) {
            resultado = "Lendario";
        } else if (xp >=5000) {
            resultado = "Avançado";
        } else if (xp >= 1000) {
            resultado = "Intermediario";
        }else{
            resultado = "Iniciante";
        }
        System.out.println(resultado);
    }
}
