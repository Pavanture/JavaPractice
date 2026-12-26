package PatternPrinting;

public class Starprinting {
    public static void main(String[] args) {

//     Find out no of rows --> outer loop
//    for each row ==> coloum count ===> what contain
//    analyase each row ===> Formula / relation

//

        for(int i=1; i<=5; i++){
            for(int j=5; j>=i; j--){
                System.out.print("#");
            }

            for(int k =2; k<=i; k++){
                System.out.print("*");
            }
            for(int b =2; b<=i; b++){
                System.out.print("*");
            }
            for(int d=5; d>=i; d--){
                System.out.print("#");
            }
            System.out.println();
        }

        for(int k=2; k<=5; k++){
            for(int l=1; l<=k; l++){
                System.out.print("#");
            }
            for(int q =5; q>=k; q--){
                System.out.print("*");
            }
            for(int b =3; b>=k; b--){
                System.out.print("*");
            }
            for(int d=1; d<=k; d++){
                System.out.print("#");
            }
            System.out.println();
        }







    }

}
