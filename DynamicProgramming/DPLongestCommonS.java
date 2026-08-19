package DynamicProgramming;

import java.util.Arrays;

public class DPLongestCommonS {
    public static int lcsRecursion(String str1, String str2, int n, int m) {
        //base case
        if (n == 0 || m == 0) {
            return 0;
        }

        if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
            return lcsRecursion(str1, str2, n - 1, m - 1) + 1;
        } else {
            int ans1 = lcsRecursion(str1, str2, n, m - 1);
            int ans2 = lcsRecursion(str1, str2, n - 1, m);
            return Math.max(ans1, ans2);
        }
    }

    public static int lcsMemoization(String str1, String str2, int n, int m, int[][] dp) {
        //base case
        if (n == 0 || m == 0) {
            return 0;
        }

        if (dp[n][m] == -1) {
            if (str1.charAt(n - 1) == str2.charAt(m - 1)) {
                dp[n][m] = lcsMemoization(str1, str2, n - 1, m - 1, dp) + 1;
            } else {
                int ans1 = lcsMemoization(str1, str2, n, m - 1, dp);
                int ans2 = lcsMemoization(str1, str2, n - 1, m, dp);
                dp[n][m] = Math.max(ans1, ans2);
            }
        }
        return dp[n][m];
    }
    public static int tab(String s1, String s2){
        int n = s1.length();
        int m = s2.length();
        int[][] dp = new int[n+1][m+1];

        // column
        for (int i = 0; i < dp.length; i++){
            dp[i][0] = 0;
        }
        // row
        Arrays.fill(dp[0], 0);

        for (int i = 1; i <= n; i++){
            for(int j = 1; j <= m; j++){
                if (s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);
                }
            }
        }
        return dp[n][m];
    }

    public static void main(String[] args) {
        String str1 = "abcde";
        String str2 = "ace";
        int[][] dp = new int[str1.length() + 1][str2.length() + 1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }

        //System.out.println(lcsRecursion(str1, str2, str1.length(), str2.length()));
        //System.out.println(lcsMemoization(str1, str2, str1.length(), str2.length(), dp));
        System.out.println(tab(str1, str2));
    }
}
