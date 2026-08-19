package DynamicProgramming;

import java.util.Arrays;

public class DPKnapsack {
    public static int recursion(int[] val, int[] wei, int n, int w) {
        if (n == 0 || w == 0) {
            return 0;
        }
        if (wei[n - 1] <= w) {
            int ans1 = val[n - 1] + recursion(val, wei, n - 1, w - wei[n - 1]);
            int ans2 = recursion(val, wei, n - 1, w);
            return Math.max(ans1, ans2);
        } else {
            return recursion(val, wei, n - 1, w);
        }
    }

    public static int memoization(int[] val, int[] wei, int[][] dp, int n, int w) {
        if (n == 0 || w == 0) {
            return 0;
        }
        if (dp[n][w] != -1) return dp[n][w];
        if (wei[n - 1] <= w) {
            int ans1 = val[n - 1] + memoization(val, wei, dp, n - 1, w - wei[n - 1]);
            int ans2 = memoization(val, wei, dp, n - 1, w);
            dp[n][w] = Math.max(ans1, ans2);
        } else {
            dp[n][w] = memoization(val, wei, dp, n - 1, w);
        }
        return dp[n][w];
    }

    public static int tabulation(int[] val, int[] wt, int W) {
        int n = val.length;
        int[][] dp = new int[n + 1][W + 1];
        // column
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = 0;
        }
        // row
        Arrays.fill(dp[0], 0);
//        dp.length = number of rows
//        dp[0].length = number of columns
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= W; j++) {
                int currWeight = wt[i - 1];
                int item = val[i - 1];
                if (currWeight <= j) {
                    dp[i][j] = Math.max(val[i-1]+dp[i-1][j-currWeight], dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][W];
    }

    public static void main(String[] args) {
        int[] val = {15, 14, 10, 45, 30};
        int[] wei = {2, 5, 1, 3, 4};
        int w = 7;
        int[][] dp = new int[val.length + 1][w + 1];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }
        System.out.println(recursion(val, wei, val.length, w));
        System.out.println(memoization(val, wei, dp, val.length, w));
        System.out.println(tabulation(val, wei, w));

    }
}
