package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex06 {

    public static void main(String[] args) {
        //Leia o input
        Scanner input = new Scanner(System.in);
        System.out.println("Escreva a largura da parede:");
        double largura = input.nextDouble();
        System.out.println("Escreva a altura da parede:");
        double altura = input.nextDouble();
        System.out.println("Escreva o valor da lata de tinta:");
        double valor = input.nextDouble();
        System.out.println("Escreva o rendimento da alta de tinta:");
        double rendimento = input.nextDouble();
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex06 ex06 = new Ex06();
        //Escreva o resultado da chamada do metodo compute() aqui
        System.out.printf(ex06.compute(largura, altura, valor, rendimento));
    }

    String compute(double L, double a, double c, double m) {
        String output = "NULL";
        //put your logic here
        double area = L * a;
        double resultado = area / m;
        int total_latas = (int) resultado;
        if (resultado > total_latas) {
            total_latas++;
        }
        double custo = total_latas * c;
        return output = total_latas + " " + custo;
    }
}

//2.0,2.0,10.0,1.99,3 30.00