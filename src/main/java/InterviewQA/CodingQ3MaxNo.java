package InterviewQA;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class CodingQ3MaxNo {
    public static void main(String[] args) {
        List<Integer> myList = Arrays.asList(10,15,8,49,25,98,98,32,15);


        Integer i = myList.stream().max(Integer::compareTo).get();
        System.out.println(i);

        System.out.println(myList.stream().min((Integer::compareTo)).get());


    }
}
