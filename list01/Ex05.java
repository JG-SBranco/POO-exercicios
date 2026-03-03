package br.edu.ifsp.list01;

import java.util.Scanner;
public class Ex05 {

    public static void main(String[] args) {
        //Leia o input
        Scanner input = new Scanner(System.in);
        System.out.println("Informe o limite de velocidade: ");
        int limite = input.nextInt();
        System.out.println("Informe o valor da multa: ");
        double multa = input.nextDouble();
        System.out.println("Informe o valor adicional: ");
        double valor_add = input.nextDouble();
        System.out.println("Informe a velocidade registrada: ");
        int velocidade = input.nextInt();
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex05 ex05 = new Ex05();
        //Escreva o resultado da chamada do mEtodo compute() aqui
        System.out.printf("%.2f%n", ex05.compute(limite, multa, valor_add, velocidade));
    }

    double compute(int L, double m, double a, int v) {
        double output =  0.00;
        //put your logic here
        if(v < L)
            return output;
        else{
            double total = v - L;
            output = total * a + m + 0.00;
            return output;

        }

    }
}
