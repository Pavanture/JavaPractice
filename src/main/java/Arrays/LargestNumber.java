package Arrays;

public class LargestNumber {
    public static int largestNum(int nums[]){
//        int largest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;
        for (int i =0; i<nums.length; i++){
//            if (nums[i]>largest){
//                largest = nums[i];
//            }
            if(nums[i]<lowest){
                lowest = nums[i];
            }
        }
//        return largest ;
        return lowest;
    }
    public static void main(String args[]){
        int nums [] = {2,3,4,5,7,65,7,8};
//        System.out.println("largestNumber =" + largestNum(nums));
        System.out.println("LowestNummb  er =" + largestNum(nums));

    }
}
