package Arrays;
import java.util.*;

public class inputOutputArrays {
    public static void main(String[] args) {
        int []marks = new int[100];
        Scanner sc = new Scanner(System.in);

        marks[0] = sc.nextInt();
        marks[1] = sc.nextInt();
        marks[2] = sc.nextInt();

        System.out.println("phys:"+marks[0]);
        System.out.println("chem:"+marks[1]);
        System.out.println("maths:"+marks[2]);

//        to find the lenght of arrays
        System.out.println("lenght of array:"+ marks.length);
    }
}
