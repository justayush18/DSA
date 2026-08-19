package Hashing;

import java.util.HashMap;

public class HMValidAnagram {

    public static boolean anagram(String s, String t) {
        if (s.length() != t.length()) return false;

        HashMap<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for (char ch : t.toCharArray()) {
            Integer chr = map.get(ch);
            if (chr != null) {
                if (chr == 1) {
                    map.remove(ch);
                } else {
                    map.put(ch, chr - 1);
                }
            } else {
                return false; // there is some character which exist in t but not in stop
            }
        }

        return map.isEmpty();
    }

    public static void main(String[] args) {
        String s = "race";
        String t = "care";
        System.out.println(anagram(s, t));
    }
}
