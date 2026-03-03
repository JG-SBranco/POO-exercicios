package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex03 {

    public static void main(String[] args) {
        //Leia o input
        Scanner input =  new Scanner(System.in);
        System.out.println("Digite o ano: ");
        int ano = input.nextInt();
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        final Ex03 ex03 = new Ex03();
        //Escreva o resultado da chamada do mé
        System.out.println(ex03.compute(ano));
    }


    String compute(int input) {
        String output = null;
        if(input <= 0)
            output = "error";
        else if(input % 400 == 0)
            output = "bissexto";
        else if(input % 4 == 0 && input % 100 != 0)
            output = "bissexto";
        else
            output = "not bissexto";

        //put your logic here
        return output;
    }
}
