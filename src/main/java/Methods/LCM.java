package Methods;

import java.util.Scanner;
// Create a program to find the least Commen Multiple (LCM) of two numbers
public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter the number : ");
        int num2 = sc.nextInt();
        int lcm = lcm(num1,num2);
        System.out.println("LCM of the two number is :"+ lcm);

    }
    public static int lcm(int num1 , int num2){
        int i=1;
        while (true){
            int factor = num1 *i;
            if(factor % num2==0){
                return factor;
            }
            i++;
        }
    }
}
