package LogicBuilding;
import java.sql.SQLOutput;
import java.util.*;
import java.util.Scanner;

public class Conditons_problems {
    public static void main(String[] args) {
        Scanner  sc = new Scanner(System.in);
//    Take a number and print whether it’s positive, negative, or zero.

//        int nums = sc.nextInt();

//        if(nums<0){
//            System.out.println("Number is negative ");
//        } else if (nums>0) {
//            System.out.println("Number is Positive ");
//        }
//        else {
//            System.out.println("Number is Zero");
//        }

//        Check if a number is even or odd
//        if(nums%2==0){
//            System.out.println("Number is Even");
//        }
//        else{
//            System.out.println("Number is ODD");
//        }

//        Check if a number is divisible by 5.

//        if(nums%5==0){
//            System.out.println("Number is divisible by 5");
//        }else{
//            System.out.println("Number is not divisible by 5");
//        }

//        Check if a number is divisible by both 3 and 5.

//        if(nums%5==0 && nums%3==0){
//            System.out.println("Number is divisible by both");
//        }else{
//            System.out.println("Number is not divisible");
//        }

//        Check if a given year is a leap year
//        int year = sc.nextInt();
//        if(year%4==0){
//            System.out.println("Leap year ");
//        }
//        else{
//            System.out.println("Not leap year");
//        }

//        Take two numbers and print the larger one
//        int nums1= sc.nextInt();
//        int nums2 = sc.nextInt();
//
//        if(nums1>nums2){
//            System.out.println(nums1 +"is greater");
//        }else{
//            System.out.println(nums2+" is grater");
//        }

//        Take three numbers and print the largest

//        int a = sc.nextInt();
//        int b = sc.nextInt();
//        int c = sc.nextInt();
//
//        if(a>b && a>c){
//            System.out.println(a + "is largest number ");
//        } else if (b>a && b>c) {
//            System.out.println( b + "is largest number ");
//        }else{
//            System.out.println( c + "is largest number");
//        }

//        Take a temperature value and print “Cold”, “Warm”, or “Hot” using range conditions.

//        int temp = sc.nextInt();
//        if(temp>=20 && temp<=29){
//            System.out.println("Temperature is Warm");
//        } else if (temp>=30) {
//            System.out.println("Temperature is Hot");
//        }else{
//            System.out.println("Temperature is Cold ");
//        }

//        Take a character and check if it’s a vowel or consonant.

//        char ch = sc.next().charAt(0);
//        char lowerCh = Character.toLowerCase(ch);
//
//        if(lowerCh >= 'a' && lowerCh<= 'z'){
//            switch (lowerCh){
//                case 'a':
//                case 'e':
//                case 'i':
//                case 'o':
//                case 'u' :
//                    System.out.println(ch +  "is a Vowel");
//                    break;
//                default:
//                    System.out.println(ch + " is a  consonant ");
//            }
//        }

//        Take a character and check whether it’s uppercase, lowercase, a digit, or a special character

        char ch = sc.next().charAt(0);

        if(Character.isUpperCase(ch)){
            System.out.println("Uppercase");
        } else if (Character.isLowerCase(ch)) {
            System.out.println("Lowercase");
        } else if (Character.isDigit(ch)) {
            System.out.println("Digit");
        }else {
            System.out.println("Special Character ");
        }

//
    }

}
