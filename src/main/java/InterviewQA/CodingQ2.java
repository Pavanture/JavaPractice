package InterviewQA;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CodingQ2 {
    public static void main(String[] args) {

        List<Integer> list= List.of(1,0,-3,0,5,-2,8,0,-4);


        List<Integer> list2 = list.stream().sorted().toList();
        List<Integer> list1 = Stream.concat(list2.stream().filter(x -> x != 0), list2.stream().filter(x -> x == 0))
                .toList();

        System.out.println(list1);

    }
}
