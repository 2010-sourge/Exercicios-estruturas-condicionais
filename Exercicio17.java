package exercicio.java;

public class Exercicio17 {
    static void main() {
        byte idade = 16;
       boolean temCnh = true;
        String resultado;

       if (idade >= 18 && temCnh) {
           resultado = "Pode dirigir";
       }else{
           resultado = "Não pode dirigir";
       }
        System.out.println(resultado);
    }
}
