package exercicio.java;

public class Exercicio27 {
    static void main() {
        byte codigoProduto = 5;
        String resultado;

        if (codigoProduto == 1) {
            resultado = "Eletronico";
        } else if (codigoProduto == 2) {
            resultado = "Alimento";
        } else if (codigoProduto == 3) {
            resultado = "Roupa";
        } else if (codigoProduto == 4) {
            resultado = "Livro";
        }else {
            resultado = "Categoria Invalida";
        }
        System.out.println(resultado);



    }
}
