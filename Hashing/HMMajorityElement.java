package Hashing;

import java.util.HashMap;

public class HMMajorityElement {
    public static void main(String[] args) {
        int[] nums = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
                map.put(i, map.getOrDefault(i, 0) + 1);
        }


        for (int i : map.keySet()){
            if (map.get(i) > nums.length/3){
                System.out.print(i);
            }
        }
    }
}
