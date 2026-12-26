package Arraylist;

import java.util.ArrayList;

public class Arraylistdemo4 {
    public static void main(String []args){
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(10);
        al1.add(20);
        al1.add(30);
        al1.add(20);
        al1.add(40);
        al1.add(20);
        al1.add(50);
        System.out.println(al1);

        int count = 0;
        for(int nums:al1){
            if (nums==20){
               count++;
            }
        }
        System.out.println("20 COUNT :"+ count);

        ArrayList<Integer> al2 = new ArrayList<>();
        for(int i=0; i<al1.size(); i++){
            int nums = al1.get(i);
            if(nums%2==0) {
                al2.add(nums);
            }
        }
        System.out.println("Even:"+al2);

        ArrayList<Integer> al3 = new ArrayList<>();
        for(int nums:al1){
            if(nums%2!=0){
                al3.add(nums);
            }
        }
        System.out.println("Odd"+al3);

    }
}
