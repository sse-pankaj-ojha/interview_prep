package strings;

public class LCSubsequence {
    static void main() {
        String text = """
                pankaj ojha
                """;
        System.out.print(text);
        String s1 = "abcde" , s2 = "ghij";
        int[][] dp = new int[s1.length()+1][s2.length()+1];
        // Initialize dp array with -1
        for (int i = 0; i <= s1.length(); i++) {
            for (int j = 0; j <= s2.length(); j++) {
                dp[i][j] = -1;
            }
        }

        int idx1 = s1.length(), idx2 = s2.length();


        int len = longestCommonSubsequence(s1, s2, idx1, idx2, dp);
       // System.out.println(len);
    }

    private static int longestCommonSubsequence(String s1, String s2, int idx1, int idx2, int[][] dp) {
        //base case
        if(idx1 == 0 || idx2 ==0)
            return 0;

        if(dp[idx1][idx2] != -1)
            return dp[idx1][idx2];

        //if match
        if(s1.charAt(idx1-1) == s2.charAt(idx2-1))
            return  dp[idx1][idx2] = 1+ longestCommonSubsequence(s1, s2, idx1 -1, idx2 -1, dp);

        //if no match
        return  dp[idx1][idx2] =  Math.max(longestCommonSubsequence(s1, s2, idx1 - 1, idx2, dp),
                longestCommonSubsequence(s1, s2, idx1, idx2 - 1, dp));
    }
}
