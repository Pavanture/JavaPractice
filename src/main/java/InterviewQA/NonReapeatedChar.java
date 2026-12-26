package InterviewQA;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class NonReapeatedChar {

    public static void main(String[] args) {


        String  str1="aabbcde";

        Character c1 = str1.chars().mapToObj(c -> (char) c).
                collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(x -> x.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst().orElse(null);

        System.out.println(c1);

        Character c = str1.chars().mapToObj(x -> (char) x).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).entrySet()
                .stream().filter(x -> x.getValue() == 2).map(Map.Entry::getKey).findFirst().orElse(null);

        System.out.println(c);

    }
}
