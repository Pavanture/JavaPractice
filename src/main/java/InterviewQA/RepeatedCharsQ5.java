package InterviewQA;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class RepeatedCharsQ5 {
    public static void main(String[] args) {
        String input = "Java Articles are Awesome";

        List<Character> list = input.chars().mapToObj(s -> Character.toLowerCase((char) s))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().filter(x -> x.getValue() >= 2).map(x -> x.getKey()).toList();

        System.out.println(list);
    }
}
