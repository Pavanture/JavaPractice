package PatternPrinting;

public class Starpattern {

    public static void main(String [] args){
//            *
//            * *
//            * * *
//            * * * *
//            * * * * *

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//      *****
//      *****
//      *****
//      *****
//      *****

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=5; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//*****
//****
//***
//**
//*
//        for(int i=5; i>=1; i--){
//            for(int j=1; j<=i; j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//1
//12
//123
//1234
//12345

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(i);
//            }
//            System.out.println();
//        }

//12345
//1234
//123
//12
//1
//        for(int i=5; i>=1; i--){
//            for(int j =1; j<=i; j++){
//                System.out.print(j +" ");
//            }
//            System.out.println();
//        }

//1
//23
//456
//78910
//1112131415
//        int n = 5;
//        int number =1;
//        for(int i=1; i<=n; i++){
//            for(int j=1; j<=i; j++){
//                System.out.print(number);
//                number++;
//
//            }
//            System.out.println(number);
//        }

//    *
//   **
//  ***
// ****
//*****
//        for(int i=1; i<=5; i++){
//            for(int j=4; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k=1; k<=i; k++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }

//    *
//   ***
//  *****
// *******
//*********

//        for(int i=1; i<=5; i++){
//            for(int j=4; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k =1; k<=i; k++){
//                System.out.print("*");
//            }
//            for(int b =2; b<=i; b++){
//                System.out.print("*");
//            }
//
//            System.out.println();
//        }

//*********
// *******
//  *****
//   ***
//    *

        for(int i=5; i>=1; i--){
            for(int j=4; j>=i; j--){
                System.out.print("$");
            }
            for(int k=1; k<=i; k++){
                System.out.print("*");
            }
            for(int a = i; a>=2; a--){
                System.out.print("*");
            }

            System.out.println();
        }

//    1
//   123
//  12345
// 1234567
//123456789

//        for(int i=1; i<=5; i++){
//            for(int j=4; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k = 1; k <= 2 * i - 1; k++){
//                System.out.print(k);
//            }
//            System.out.println();
//        }

//        1
//       121
//      12321
//     1234321
//    123454321

//        for(int i=1; i<=5; i++){
//            for(int j=4; j>=i; j--){
//                System.out.print(" ");
//            }
//            for(int k =1; k<=i; k++){
//                System.out.print(k);
//            }
//            for(int a = i - 1; a >= 1; a--) {
//                System.out.print(a);
//            }
////
//            System.out.println();
//        }

//        *****
//        *   *
//        *   *
//        *   *
//        *****

//        for(int i=1; i<=5; i++){
//            if(i==1 || i==5){
//                System.out.print("*****");
//            }
//            else{
//                System.out.print("*   *");
//            }
//            System.out.println();
//        }

//        *   *
//         * *
//          *
//         * *
//        *   *


//        for(int i=1; i<=5; i++) {
//            for (int j = 1; j <=5; j++) {
//                if(i==j || i+j==6){
//                    System.out.print("*");
//                }
//                else{
//                    System.out.print(" ");
//                }
//            }
//
//            System.out.println();
//        }

//. . * . .
//. . * . .
//* * * * *
//. . * . .
//. . * . .

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=5; j++){
//                if(j==3 || i==3){
//                    System.out.print("*");
//                }
//                else{
//                    System.out.print(" ");
//                }
//
//            }
//            System.out.println();
//        }
//12345
//12345
//12345
//12345
//12345

//        for(int i=1; i<=5; i++){
//            for(int j=1; j<=5; j++){
//                System.out.print(j);
//            }
//            System.out.println();
//        }
//1
//22
//333
//4444
//55555

        for(int i =1; i<=5; i++){
            for(int j=1; j<=i; j++){
                System.out.print(i);
            }
            System.out.println();
        }
















    }

}
