package Arrays;

public class LargestElements {
    public static int Findlargest(int array[]){
        int largestElement=array[0];
        for(int i=0; i<array.length; i++){
            if(array[i]>largestElement)
                largestElement= array[i];
        }
        return largestElement;
    }
    public static void main(String[] args) {
        int[] arr = {49,494,30,345,5830,4583};
        int largessstValue = Findlargest(arr);
        System.out.println("largest value is :"+ largessstValue);
    }
}
