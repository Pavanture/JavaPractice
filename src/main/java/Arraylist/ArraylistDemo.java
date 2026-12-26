package Arraylist;

import java.util.ArrayList;

public class ArraylistDemo {
    public static void main(String[] args ){
        ArrayList al1 = new ArrayList<>();

        al1.add("pavan");
        al1.add("rahul");
        al1.add("amit");
        al1.add("priya");
        al1.add("Ravi");

        System.out.println(al1);

        al1.remove(2);
        System.out.println(al1);
    }
}
