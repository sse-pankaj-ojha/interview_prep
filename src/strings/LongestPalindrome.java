package strings;

public class LongestPalindrome {
    static void main() {
        String str = "abrbadaadab";


        String res = longestPalindrome(str);
        System.out.println(res);
    }

    private static String longestPalindrome(String str) {
        if(str.length() <=1) return str;

        String result = "";

        for(int i =1;i<str.length();i++){
            //odd length
            int lo = i;
            int hi = i;


            while (str.charAt(lo) == str.charAt(hi)) {
                lo--;
                hi++;
                if (lo == -1 || hi == str.length()) {
                    break;
                }
            }

            String palindrome = str.substring(lo + 1, hi);
            if (palindrome.length() > result.length())
                result = palindrome;


            //even length
            lo = i-1;
            hi = i;

            while(str.charAt(lo) == str.charAt(hi)){
                lo--;
                hi++;
                if(lo == -1 || hi == str.length()){
                    break;
                }
            }

            palindrome = str.substring(lo+1, hi);
            if(palindrome.length()>result.length())
                result  = palindrome;


        }
        return result;
    }
}
