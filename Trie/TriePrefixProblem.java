package Trie;

import java.util.Arrays;

public class TriePrefixProblem {
    public static class Node {
        Node[] arr = new Node[26];
        boolean eow;
        int freq;

        public Node() {
            eow = false;
            Arrays.fill(arr, null);
            freq = 1;
        }
    }

    public static Node root = new Node();

    public static void insert(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (curr.arr[idx] == null) {
                curr.arr[idx] = new Node();
            } else {
                curr.arr[idx].freq++;
            }
            curr = curr.arr[idx];
        }
        curr.eow = true;
    }

    public static void prefix(String str) {
        Node curr = root;
        StringBuilder pre = new StringBuilder();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int idx = ch - 'a';
            pre.append(ch);
            if (curr.arr[idx].freq == 1) {
                System.out.println(pre);
                return;
            }
            curr = curr.arr[idx];
        }
    }

    public static boolean startWith(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            int idx = str.charAt(i) - 'a';
            if (curr.arr[idx] == null) {
                return false;
            }
            curr = curr.arr[idx];
        }
        return true;
    }

    public static void main(String[] args) {
        String[] arr = {"zebra", "dog", "duck", "dove"};
        String str = "do";
        for (String s : arr) {
            insert(s);
        }
        for (String s : arr) {
            prefix(s);
        }
        System.out.println(startWith(str));
    }
}
