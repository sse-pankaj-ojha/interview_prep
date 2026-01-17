package leetcode;

public class RemoveAll {
    static void main() {
        String s = "daabcbaabcbc", part = "abc";
        while (true) {
            int i = s.indexOf(part);
            if(i == -1) break;
            s = s.substring(0, i) + s.substring(i + part.length());
        }
         System.out.println(s);

    }
}
