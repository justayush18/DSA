package DynamicProgramming;

import java.util.Arrays;

public class DPMatrixChainMultiplication {
    public static int recursion(int[] arr, int i, int j) {
        // base case
        if (i == j) {
            return 0;
        }
        int answer = Integer.MAX_VALUE;
        for (int k = i; k <= j - 1; k++) {
            int cost = recursion(arr, i, k) + recursion(arr, k + 1, j) + (arr[i - 1] * arr[k] * arr[j]);
            answer = Math.min(answer, cost);
        }
        return answer;
    }

    public static int memoization(int[] arr, int i, int j, int[][] dp) {
        // base case
        if (i == j) {
            return 0;
        }
        int ans = Integer.MAX_VALUE;
        if (dp[i][j] == -1) {
            for (int k = i; k <= j - 1; k++) {
                int cost1 = memoization(arr, i, k, dp);
                int cost2 = memoization(arr, k + 1, j, dp);
                int cost3 = arr[i - 1] * arr[k] * arr[j];
                int fullCost = cost1 + cost2 + cost3;
                ans = Math.min(ans, fullCost);
            }
        } else {
            return dp[i][j];
        }
        return dp[i][j] = ans;
    }

    public static int tabulation(int[] arr) {
        int n = arr.length;
        int[][] dp = new int[n][n];
        for (int a = 0; a < dp.length; a++) {
            dp[a][a] = 0;
        }
        for (int len = 2; len <= n - 1; len++) {
            for (int i = 1; i <= n - len; i++) {
                int j = i + len - 1;
                dp[i][j] = Integer.MAX_VALUE;
                for (int k = i; k <= j - 1; k++) {
                    int cost1 = dp[i][k];
                    int cost2 = dp[k + 1][j];
                    int cost3 = arr[i - 1] * arr[k] * arr[j];
                    int full = cost1 + cost2 + cost3;
                    dp[i][j] = Math.min(full, dp[i][j]);
                }
            }
        }
        return dp[1][n-1];
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 3};
        int n = arr.length;
//        int[][] dp = new int[n][n];
//        for (int i = 0; i < dp.length; i++) {
//            Arrays.fill(dp[i], -1);
//        }
//        System.out.println(recursion(arr, 1, arr.length - 1));
//        System.out.println(memoization(arr, 1, n-1, dp));
        System.out.println(tabulation(arr));
    }
}
