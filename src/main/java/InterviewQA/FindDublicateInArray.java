package InterviewQA;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDublicateInArray {

    public static void main(String[] args) {

        List<Integer> List= Arrays.asList(1,2,3,4,5,6,7,8,9,2,3,4,5,6);

        int[] arr ={1,2,4,5,6,67,8,9,4,6,78};

        //Arrays.stream(arr) -convert arrays into stream int[]->IntSream

        //.boxed ->IntStream-> Stream<Integer> Collection grouping by work with objects not premitives

        java.util.List<Integer> list = Arrays.stream(arr).boxed().collect(Collectors.
                        groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().filter(entry -> entry.getValue() > 1).map(Map.Entry::getKey).toList();

        System.out.println(list);
    }
}
