package Methods;

import java.util.Scanner;

// Create a program to sum of all odd numbers from 1 to a specified number N
public class SumOfOdd {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();
        int sum = sumOfAllOddNumbers(num);
        System.out.println(sum);


    }
    public static int sumOfAllOddNumbers(int num){
        int sum = 0;
        for(int i=1; i<=num; i++){
            if(i%2!=0){
                sum +=i;
            }
        }
        return sum;
    }



}
