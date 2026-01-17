package leetcode;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//https://leetcode.com/problems/uncommon-words-from-two-sentences/description/
public class UnCommonWords {
    static void main() {
        String s1 = "apple apple";
        String s2 = "banana guava";

        String[] res = unCommonWords(s1, s2);
        System.out.println("Uncommon words with one occurrence: " + Arrays.toString(res));
    }

    private static String[] unCommonWords(String s1, String s2) {
        String combined = s1 + " " + s2;
        List<String> list = Arrays.stream(combined.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting())).
                entrySet().stream()
                .filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();

        String[] result = new String[list.size()];
        int idx=0;
        for(String str : list) {
            result[idx++] = str;
        }
        return result;
    }
}
