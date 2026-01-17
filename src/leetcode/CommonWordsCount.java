package leetcode;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//https://leetcode.com/problems/count-common-words-with-one-occurrence/description/
public class CommonWordsCount {
    static void main() {
        String[] words1 = {"leetcodes", "is", "is"};
        String[] words2 = {"leetcode", "is", "great", "fun"};

        int res = countCommonWords(words1, words2);
        System.out.println("Count of common words with one occurrence: " + res);
    }

    private static int countCommonWords(String[] words1, String[] words2) {
        List<String> list = Arrays.stream(words1)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();


        List<String> list2 = Arrays.stream(words2)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())).entrySet()
                .stream().filter(stringLongEntry -> stringLongEntry.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();



        return Math.toIntExact(list.stream()
                .filter(list2::contains)
                .count());

    }
}
