package InterviewQA;

import java.util.Arrays;

public class Anagram {

    public static void main(String[] args) {

        //anagram

        String s1="silent";
        String s2="listen";

        char[] arr=s1.toCharArray();
        char[]arr2=s2.toCharArray();
        Arrays.sort(arr);
        Arrays.sort(arr2);

        System.out.println(Arrays.equals(arr,arr2));


    }
}
