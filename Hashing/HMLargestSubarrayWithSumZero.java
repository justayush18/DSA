package Hashing;

import java.util.HashMap;

public class HMLargestSubarrayWithSumZero {
    public static void main(String[] args) {
        int[] arr = {15,-2,2,-8,1,7,10};
        int len = 0, sum = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j = 0; j < arr.length; j++) {
            sum = sum + arr[j];
            if (map.containsKey(sum)){
                len = Math.max(len, j - (map.get(sum)));
            } else{
                map.put(sum, j);
            }
        }
        System.out.println(len);
    }
}
