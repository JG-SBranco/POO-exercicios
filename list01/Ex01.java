package br.edu.ifsp.list01;

import java.util.Scanner;

class Ex01 {
      String plan_book(int amount_Book) {
          if(amount_Book <= 0)
              return "error";
          final double plan_A = amount_Book * 0.25 + 7.50;
          final double plan_B = amount_Book * 0.5 + 2.5;

          if (plan_A < plan_B)
              return "Plan A";

          else if (plan_B < plan_A)
              return "Plan B";

          else
              return "indifferent";


      }


     public static void main(String[] args) {
        final Scanner input = new Scanner(System.in);
        System.out.println("How many books: ");
        final int books = input.nextInt();
        final Ex01 ex01 = new Ex01();

        System.out.println(ex01.plan_book(books));
    }


}

