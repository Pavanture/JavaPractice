package Methods;

import java.sql.SQLOutput;
import java.util.Scanner;

// Create a program that computes the sum of digits of an integer
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number : ");
        int num = sc.nextInt();
        int sum = sumOfDigits(num);
        System.out.println("Sum of Digits : "+ sum);

    }

    public static int sumOfDigits(int num){
        int sum=0;
        while (num>0){
            sum = sum +(num%10);
            num /=10;
        }
        return sum;
    }
}
