package Arrays;

public class CreateArray {
    public static void total(int nums[]){
        int totalNumber =0;
        for(int i=0; i<nums.length; i++){
            totalNumber=totalNumber+nums[i];
        }
        System.out.println("Total Sum ="+totalNumber);
    }
    public static void main(String args[]){
        int nums[] ={1,2,3,4,5,6};
        total(nums);
//        to print a Array
        for(int i=0; i<nums.length; i++){
            System.out.print(nums[i]+" ");
        }
    }
}
