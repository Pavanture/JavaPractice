package Methods;

//Create a program to check whether the given number is prime

import java.util.Scanner;

public class NumberIsPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = sc.nextInt();
        boolean primeNumber = primeNumber(num);
        if(primeNumber){
            System.out.println("Your number is prime ");
        }else {
            System.out.println("Your number is not prime ");
        }

    }

    public static boolean primeNumber(int num){
        for(int i=2; i<num; i++) {
            if (num % i == 0) {
                return false;
            }

        }
        return true;
    }
}
