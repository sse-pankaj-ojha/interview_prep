package strings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LongestSubstring {
    static void main() {
        String str = "vsvdf";

        longestSubstringWithoutRepeatingUsingMap(str);
        longestSubstringWithoutRepeatingUsingList(str);
    }


    private static void longestSubstringWithoutRepeatingUsingList(String str) {
        int start =0;
        int end = 0;
        int maxlen = 0;
        List<Character> list = new ArrayList<>();

        while (end<str.length()){
            if(!list.contains(str.charAt(end))){
                list.add(str.charAt(end));
                end++;
            } else{
                list.remove(Character.valueOf(str.charAt(start)));
                start++;
            }
            maxlen = Math.max(maxlen, list.size());
        }
        System.out.println(maxlen);

    }


    //Approach 2
    private static void longestSubstringWithoutRepeatingUsingMap(String str) {

        int left =0;
        int right = 0;
        int maxlen = 0;

        Map<Character, Integer> map = new HashMap<>();

        for(char c : str.toCharArray()){
            if (map.containsKey(c)) {
                if(map.get(c)>= left)
                    left = map.get(c) + 1;
            }
            map.put(c, right);
            maxlen = Math.max(maxlen, (right - left) + 1);
            right++;
        }

        System.out.println(maxlen);
    }
}
