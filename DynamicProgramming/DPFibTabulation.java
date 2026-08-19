package DynamicProgramming;

public class DPFibTabulation {
    public static int fib(int n){
        //Whenever you want to store values from 0 to n, you need n + 1 spaces.
        int[] dp = new int[n+1];
        dp[0] = 0;
        dp[1] = 1;
        for (int i = 2; i < dp.length; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }

    public static void main(String[] args) {
        int n = 2;
        System.out.println(fib(n));
    }
}
