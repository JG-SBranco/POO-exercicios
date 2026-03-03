package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex09 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int idade = 0;
        int[] lista_idade = new int[50];

        int i = 0; // controla a posição do vetor

        while (true) {
            System.out.println("Digite a idade (negativo para parar): ");
            idade = input.nextInt();

            if (idade < 0 || i >= 50) {
                break;
            }

            lista_idade[i] = idade; // guarda no vetor
            i++;
        }

        Ex09 ex09 = new Ex09();

        // manda também quantas posições foram usadas
        System.out.println(ex09.compute(lista_idade, i));
    }

    String compute(int[] input, int tamanho) {

        double media = 0;
        int maiores = 0;
        int velhos = 0;

        for (int i = 0; i < tamanho; i++) {

            media += input[i];

            if (input[i] >= 18)
                maiores++;

            if (input[i] >= 75)
                velhos++;
        }

        media = media / tamanho;

        double porcentagemVelhos = ((double) velhos / tamanho) * 100;

        return media + " " + maiores + " " + porcentagemVelhos + "%";
    }
}