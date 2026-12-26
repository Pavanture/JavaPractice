package Arrays;

//passing Array as arguments
public class ArrayCC {
    public static void update( int marks[] ){
        for (int i=0; i<marks.length; i++){
            marks[i] = marks[i]+1;
        }

    }
    public static void main(String [] args){
        int [] marks = {56,78,97,54};
        update(marks);
        for (int i=0; i<marks.length; i++){
            System.out.print(marks[i]+" ");
        }
        System.out.println();
    }
}
