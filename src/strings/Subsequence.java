package strings;

public class Subsequence {
    static void main() {
        String s = "abc";

        printAllSubsequences(s, 0, "");
    }

    private static void printAllSubsequences(String str, int idx, String result) {
        if (idx == str.length()) {
            System.out.println(result);
            return;
        }
        char ch = str.charAt(idx);
        //to be
        printAllSubsequences(str, idx + 1, result + ch);
        //not to be
        printAllSubsequences(str, idx + 1, result);
    }
}
