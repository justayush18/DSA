package DynamicProgramming;

public class DPEditDistance {
    public static int tabulation(String str1, String str2){
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n+1][m+1];
        for (int i = 0; i< dp.length; i++){
            dp[i][0] = i;
        }
        for (int i = 0; i < dp[0].length; i++){
            dp[0][i] = i;
        }
        for(int i = 1; i <= n; i++){
            for (int j = 1; j <= m; j++){
                if (str1.charAt(i-1) == str2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1];
                } else {
                    dp[i][j] = Math.min(dp[i][j-1]+1, Math.min(dp[i-1][j-1] + 1, dp[i-1][j] + 1));
                }
            }
        }
        return dp[n][m];
    }
    public static void main(String[] args) {
        String s = "intention";
        String s2 = "execution";
        System.out.println(tabulation(s, s2));
    }
}
