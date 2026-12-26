package Arrays;

import java.util.*;
public class findElementinArray {

    public static int linearSearch(int nums[],int key) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String args[]) {
        int[] nums = {2, 3, 4, 5, 6, 7, 8};
        Scanner sc = new Scanner(System.in);
        int key = sc.nextInt();
        int index = linearSearch(nums ,key);
        if(index == -1){
            System.out.println("not found");
        }else{
            System.out.println("key is at index="+ index );
        }
    }
}

// time complexxity = O(n)
// space complexity = nahi mahiti
