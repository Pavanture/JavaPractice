package Arraylist;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylistdemo3 {
    public static void main (String[]args){
        ArrayList<Integer> al1 = new ArrayList<>();

        al1.add(5);
        al1.add(3);
        al1.add(8);
        al1.add(1);
        al1.add(9);
        al1.add(2);
        al1.add(7);
        al1.add(4);
        al1.add(6);

        System.out.println(al1);
        Collections.sort(al1);
        System.out.println("Sorted :"+al1);
        System.out.println("Largest:"+Collections.max(al1));
        System.out.println("Smallest:"+Collections.min(al1));
        Collections.reverse(al1);
        System.out.println("Reverse:"+al1);

    }
}
//Ek ArrayList of integers banao:
//        [5, 3, 8, 1, 9, 2, 7, 4, 6]
//
//List ko sort karo (Collections.sort())
//Sorted list print karo
//Largest number find karo (Collections.max())
//Smallest number find karo (Collections.min())
//List ko reverse karo (Collections.reverse())
//Final reversed list print karo