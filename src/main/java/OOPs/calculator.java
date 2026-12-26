package OOPs;

import java.sql.SQLOutput;
import java.util.Scanner;

class calculators {

    public void menu(){
            System.out.println("Enter Your Choice:");
            System.out.println("1.Addition");
            System.out.println("2.substraction");
            System.out.println("3.multiplication");
            System.out.println(("4.division"));
            System.out.println("5.Exit");

            Scanner sc= new Scanner(System.in);
            int opt = sc.nextInt();

            if(opt==1){
                addition();
            } else if (opt==2) {
                substraction();
            } else if (opt==3) {
                multiplication();
            } else if (opt==4) {
                division();
            }else if (opt==5) {
                return;
            }else{
                System.out.println("Enter valid choice");
            }

    }
     public void addition(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

         System.out.println("Addition:"+(a+b));
         menu();
    }

    public void substraction(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Substraction:"+(a-b));
        menu();
    }
    public void multiplication(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("Multiplication:"+ a*b);
        menu();

    }
    public void division(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("division:"+a%b);
        menu();
    }
}

public class calculator {
    public static void main (String [] args){
        calculators obj = new calculators();
        obj.menu();
    }
}
