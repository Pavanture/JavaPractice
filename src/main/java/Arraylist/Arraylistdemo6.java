package Arraylist;

import java.util.ArrayList;

//[5, 10, 15, 20, 25, 30, 35, 40]
public class Arraylistdemo6 {
    public static void main(String [] args) {
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(5);
        al1.add(10);
        al1.add(15);
        al1.add(20);
        al1.add(25);
        al1.add(30);
        al1.add(35);
        al1.add(40);

        System.out.println(al1);

        al1.removeIf(num -> num<10);
        System.out.println("After removing lessthan 10 :"+al1);

        al1.removeIf(num -> num>30);
        System.out.println("Aftern removing greater then 30"+ al1);


    }

}
