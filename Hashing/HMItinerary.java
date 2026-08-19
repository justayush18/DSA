package Hashing;

import java.util.HashMap;

public class HMItinerary {
    public static String getStart(HashMap<String, String> map) {
        HashMap<String, String> reverse = new HashMap<>();
        for (String key : map.keySet()) {
            reverse.put(map.get(key), key);
        }
        // from, to -> in reverse to, from;

        for (String key : map.keySet()) {
            if (!reverse.containsKey(key)) {
                return key;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        HashMap<String, String> map = new HashMap<>();
        map.put("Chennai", "Bengaluru");
        map.put("Mumbai", "Delhi");
        map.put("Goa", "Chennai");
        map.put("Delhi", "Goa");

        String start = getStart(map);
        System.out.print(start);
        for (String _ : map.keySet()) {
            System.out.print(" -> " + map.get(start));
            start = map.get(start);
        }
    }
}
