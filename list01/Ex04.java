package br.edu.ifsp.list01;
import java.util.Scanner;

public class Ex04 {

    public static void main(String[] args) {
        //Leia o input
        Scanner input = new Scanner(System.in);
        System.out.println("Digite quanto dinheiro Osmar tem: ");
        int carteira = input.nextInt();
        System.out.println("Digite quanto custa cada chocolate: ");
        int preco = input.nextInt();
        System.out.println("Digite quantas embalagens por promocão: ");
        int embalagens = input.nextInt();
        //Crie uma variável do tipo deste arquivo. Exemplo: Ex02 ex = new Ex02();
        Ex04 ex04 = new Ex04();
        //Escreva o resultado da chamada do metodo compute() aqui
        System.out.println(ex04.compute(carteira,preco,embalagens));
    }

    int compute(int n, int c, int m) {
        int output =  -1;
        //put your logic here
        if(n <= 0 || c <= 0 || m <= 0)
            return output;
        int embalagem = 0;
        int compra = n / c;
        embalagem = compra;
        int promo = embalagem / m;
        embalagem = (embalagem % m) + promo;
        int total = promo + compra;
        while(embalagem >= m){
            promo = embalagem / m;
            embalagem = embalagem % m + promo;
            total += promo;
        }
        output = total;


        return output;



    }
}
//10,2,5,6", "12,4,4,3","8467,5,2,3385", "43203,60,5,899","6,2,2,5", "12,2,2,11","1000,10,10,111