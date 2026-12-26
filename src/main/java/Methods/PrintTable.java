package Methods;

import java.util.Scanner;

// Develop a program that print the multiplication table for a given number
public class PrintTable {
    public static void main(String [] args){
      Scanner sc = new Scanner(System.in);
        System.out.println("Enter your number : ");
        int Num = sc.nextInt();
        printMultiplicationTable(Num);
    }

    public static  void printMultiplicationTable(int Num){
        int multiplication = 0;
        for(int i=1; i<=10; i++){
             multiplication = i*Num;
            System.out.println(multiplication);
        }

    }

}
