package Methods;

import java.util.Scanner;
// Create a program to find the gratest Common Division (GCD) of two numbers

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the frist number : ");
        int frist = sc.nextInt();
        System.out.println("Enter the second number : ");
        int second = sc.nextInt();
        int gcm = gcm(frist , second);
        System.out.println("GCM of two number is : "+ gcm);


    }

    public static int gcm(int num1, int num2){
        int gcd =1;
        int i=2;
        int least = least(num1 , num2);
        while (i<= least){
            if(num1 %i==0 && num2%i==0){
                gcd=i;
            }
            i++;
        }
        return gcd;
    }
    public static int least(int num1 , int num2){
        if(num1<num2){
            return num1;
        } else {
            return num2;
        }
    }
}
