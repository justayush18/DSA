package DynamicProgramming;

public class DPTargetSum {
    public static boolean targetSum(int[] val, int sum) {
        int n = val.length;
        boolean[][] dp = new boolean[n + 1][sum + 1];
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = true;
        }
        // i = item/values and j = sum
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= sum; j++) {
                int v = val[i - 1];
                if (v <= j && dp[i - 1][j - v]) {
                    dp[i][j] = true;
                } else if(dp[i - 1][j]){
                    dp[i][j] = true;
                }
            }
        }
        return dp[n][sum];
    }

    public static void main(String[] args) {
        int[] val = {4, 2, 7, 1, 3};
        int sum = 10;
        System.out.println(targetSum(val, sum));
    }
}
