package br.edu.ifsp.list01;

import java.util.Scanner;




public class Ex02 {

    public static void main(String[] args) {
        //Leia o input
        final Scanner input = new Scanner(System.in);
        System.out.println("Write the sides of triangle \"X Y Z\" ");
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        final Ex02 ex02 = new Ex02();

        System.out.println(ex02.compute(a,b,c));




    }

    String compute(int a, int b, int c) {
        boolean comp_1 = a == b;
        boolean comp_2 = a == c;
        boolean comp_3 = c == b;


        //put your logic here
        if(a <= 0 || b <= 0 || c <= 0)
            return "error";
        else if(a + b <= c || c + b <= a || a + c <= b)
            return "does not form a triangle";
        else if (comp_1 && comp_2)
            return "Equilátero";
        else if (comp_1 || comp_2 || comp_3)
            return "isósceles";
        else
            return "Escaleno";
    }
}
