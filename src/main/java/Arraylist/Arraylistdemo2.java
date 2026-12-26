package Arraylist;

import java.util.ArrayList;

public class Arraylistdemo2 {
    public static void main(String[]args){
        ArrayList<Integer> al2 =new ArrayList();

        al2.add(10);
        al2.add(20);
        al2.add(30);
        al2.add(40);
        al2.add(50);
        System.out.println(al2);

        System.out.println("Size:"+al2.size());
        System.out.println("30 Found"+al2.contains(30));
        al2.set(1,99);

        System.out.println(al2);
    }
}
