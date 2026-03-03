package br.edu.ifsp.list01;
import java.util.Scanner;
/*
    Alan quer comprar limões para fazer uma limonada. Próximo da sua casa há um mercadinho que vende limões da seguinte
    forma: O primeiro limão é vendido por C centavos, o segundo por C − 1 centavos, o terceiro por C − 2 e assim
    por diante até o menor valor de 1 centavo. Por exemplo, se C = 3 e Alan quiser comprar *5* limões, o preço total
    será 3 + 2 + 1 + 1 + 1 = 8.

    Faça um programa que leia dois inteiros *N* e *C* que indicam respectivamente o número de limões e o valor em
    centavos do primeiro limão. Em seguida imprima o valor total em centavos.

    ### Exemplos de entrada e saída:

    | Entrada  | Saída  |
    | -------  | ------ |
    | 5 3      | 8      |
    | 3 3      | 6      |

    Fonte: Adaptado de https://neps.academy/problem/193
    => Exercício gentilmente cedido pelos profs. Jorge Cutigi e Adenilso Simão (ICMC/USP)
*/
public class Ex08 {

    public static void main(String[] args) {
        //Leia o input
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o N:");
        int limoes = input.nextInt();
        System.out.println("Digite o C:");
        int valor = input.nextInt();

        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex08 ex08 = new Ex08();
        //Escreva o resultado da chamada do metodo compute() aqui
        System.out.println(ex08.compute(limoes,valor));
    }

    int compute(int n, int c) {
        int output = 0;
        //put your logic here
        int i,money=c;
        for(i=0;i<n;i++){
            output += money;
            if(money > 1)
                money --;
        }
        return output;
    }
}
//"9343,1647,1364824"