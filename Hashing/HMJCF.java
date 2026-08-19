package Hashing;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.TreeMap;

public class HMJCF {
    public static void main(String[] args) {
        HashMap <String, Integer> map  = new HashMap<>();
        map.put("india", 211);
        map.put("italy", 686);
        map.put("pakistan", 836);
        map.put("us", 274);
        map.put("china", 95);
        System.out.println(map);
//        map.remove("china");
//        System.out.println(map);
//        System.out.println(map.get("con"));
//        System.out.println(map.containsKey("italy"));

        // Linked HM
        LinkedHashMap<String , Integer> lmap = new LinkedHashMap<>();
        lmap.put("india", 211);
        lmap.put("italy", 686);
        lmap.put("pakistan", 836);
        lmap.put("us", 274);
        lmap.put("china", 95);
        System.out.println(lmap);

        // tree map
        TreeMap <String, Integer> tmap = new TreeMap<>();
        // as per key will be sorted in by-default ascending order
        tmap.put("india", 211);
        tmap.put("italy", 686);
        tmap.put("pakistan", 836);
        tmap.put("us", 274);
        tmap.put("china", 95);
        System.out.println(tmap);
    }
}
