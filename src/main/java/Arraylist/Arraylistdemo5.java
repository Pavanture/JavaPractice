package Arraylist;

import Arrays.LargestElements;

import java.util.ArrayList;

public class Arraylistdemo5 {
    public static void main(String [] args){
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(15);
        al1.add(3);
        al1.add(9);
        al1.add(7);
        al1.add(12);
        al1.add(5);
        al1.add(18);
        al1.add(1);

        System.out.println(al1);

        int max = al1.get(0);
        for(int nums:al1){
            if (nums>max){
                max=nums;
            }
        }
        System.out.println("Max number :"+max);
    }
}
