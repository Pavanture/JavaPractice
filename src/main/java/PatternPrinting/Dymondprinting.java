package PatternPrinting;

public class Dymondprinting {
    public static void main(String args[]){
        for(int i=1; i<=5; i++){
            for(int j=5; j>=i; j--){
                System.out.print("#");
            }

            for(int k =1; k<i; k++){
                System.out.print("  ");
            }
            for(int b =2; b<=i; b++){
                System.out.print("  ");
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
            for(int q =5; q>k; q--){
                System.out.print(" ");
            }
            for(int b =3; b>=k; b--){
                System.out.print(" kgru[pw=]s7\n nm,./");
            }
            for(int d=1; d<=k; d++){
                System.out.print("#");
            }
            System.out.println();
        }



    }

}
