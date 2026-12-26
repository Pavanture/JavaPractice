package InterviewQA;

public class ReverseStringQ6 {

    public static void main(String[] args) {

        String str1="ab, d";
        String Reverse2="";
        char[] arr= str1.toCharArray();

        // option 1

        String Reverse= new StringBuilder(str1).reverse().toString();

        System.out.println(Reverse);

        //option 2

        for(int i=str1.length()-1;i>=0;i--){
            Reverse2+=str1.charAt(i);
        }
        System.out.println(Reverse2);

        //option3

        int left=0;
        int right=arr.length-1;

        while (left<right){
            char temp=arr[left];
            arr[left]=arr[right];
            arr[right]=temp;

            left++;
            right--;

        }
        String reverse3=new String(arr);

        System.out.println(reverse3);

    }
}
