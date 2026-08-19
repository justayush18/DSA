package DynamicProgramming;

import java.util.Arrays;

public class DPLongestCommonSubstring {
    public static int sub(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n+1][m+1];

        for (int i = 0; i < dp.length; i++){
            dp[i][0] = 0;
        }
        // row
        Arrays.fill(dp[0], 0);
        int ans = 0;
        for (int i = 1; i <= n; i++){
            for (int j = 1; j <= m; j++){
                if (str1.charAt(i-1) == str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] +1;
                    ans = Math.max(ans, dp[i][j]);
                } else{
                    dp[i][j] = 0;
                }
            }
        }
        return ans;
    }
    public static void main(String[] args) {
        String str1 = "abcde";
        String str2 = "sbcde";
        System.out.println(sub(str1, str2));
    }
}
