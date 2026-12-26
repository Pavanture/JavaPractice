package InterviewQA;

import java.util.Map;
import java.util.TreeMap;

public class InterviewCodingsQ {

    public static void main(String[] args) {

        int[] array = {1, 2, 3, 4, 5, 6, 6, 3, 4, 5, 6, 6, 76, 7, 7, 7};

        Map<Integer, Integer> result = new TreeMap<>();


        for (int num : array) {

            result.put(num, result.getOrDefault(num, 0)+ 1);

        }

        System.out.println(result);
    }

}
