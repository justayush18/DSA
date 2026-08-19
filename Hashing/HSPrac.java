package Hashing;

import java.util.*;

public class HSPrac {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        LinkedHashSet<Integer> lset = new LinkedHashSet<>();
        TreeSet<Integer> tset = new TreeSet<>();

        set.add(777);
        set.add(977);
        set.add(539);
        set.add(872);
        set.add(171);

        lset.add(777);
        lset.add(977);
        lset.add(539);
        lset.add(872);
        lset.add(171);

        tset.add(777);
        tset.add(977);
        tset.add(539);
        tset.add(872);
        tset.add(171);

//        System.out.println(set);
//        System.out.println(lset);
//        System.out.println(tset);

        // iteration - 1
        for (int i : set) {
            System.out.println(i);
        }
        //iteration - 2
        Iterator<Integer> i = set.iterator();
        while (i.hasNext()){
            System.out.println(i.next());
        }
    }
}
