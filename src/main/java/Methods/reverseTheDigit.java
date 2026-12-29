package Methods;

// Create a program to reverse the digit of a number

import java.sql.SQLOutput;
import java.util.Scanner;

public class reverseTheDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("please Enter the Number : " );
        int num = sc.nextInt();
        int reverse = reverse(num);
        System.out.println("Reverse the number is :"+ reverse);
    }
    public static int reverse(int num){
       int newNum= 0;
       while(num>0){
           int digit = num %10;
           newNum = newNum * 10 + digit;
           num /=10;
       }
        return newNum;
    }
}
