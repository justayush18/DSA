package DynamicProgramming;

import java.util.Arrays;

public class DPUnbounded {
    public static int unbounded(int[] val, int[] weight, int cap) {
        int n = val.length;

        int[][] dp = new int[n + 1][cap + 1];
        // column
        for (int i = 0; i < dp.length; i++) {
            dp[i][0] = 0;
        }
        //row
        // Take the first row (dp[0]) and fill every element with 0
        Arrays.fill(dp[0], 0);

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= cap; j++) {
                int value = weight[i - 1];
                int wei = val[i - 1];
                if (wei <= j) {
                    dp[i][j] = Math.max(value + dp[i][j-wei], dp[i-1][j]);
                } else {
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][cap];
    }

    public static void main(String[] args) {
        int[] length = {1,2,3,4,5,6,7,8};
        int[] weight = {1,5,8,9,10,17,17,20};
        int cap = 8;
        System.out.println(unbounded(length, weight, cap));
    }
}
