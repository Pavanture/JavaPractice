package Arraylist;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamApis {


    public static void main(String[] args) {
        System.out.println("Stream Apis");


        List<Integer> list = Arrays.asList(1, 2, 34, 4, 5, 6, 7, 78, 8);
        List<String> list1 = Arrays.asList("pavan", "omkar", "ramesh", "rahuke");
        List<String> o = list1.stream().filter(x -> x.startsWith("o")).toList();
        System.out.println(o);
        List<Integer> collect = list.stream().filter(x -> x % 2 == 0).collect(Collectors.toList());
        System.out.println(collect);
        System.out.println(list.stream().sorted(Integer::compareTo).collect(Collectors.toList()));


    }
}
