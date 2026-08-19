package Trie;

public class TrieUniqueSubString {
    public static class Node {
        Node[] arr = new Node[26];
        boolean eow = false;
    }

    public static Node root = new Node();

    public static void insert(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            int idx = ch - 'a';
            if (curr.arr[idx] == null) {
                curr.arr[idx] = new Node();
            }
            curr = curr.arr[idx];
        }
        curr.eow = true;
    }

    public static int countNode(Node root) {
        // base
        if (root == null) return 0;
        int count = 0;
        for (int i = 0; i < 26; i++) {
            if (root.arr[i] != null) {
                count += countNode(root.arr[i]);
            }
        }
        return count + 1;
    }

    public static void main(String[] args) {
        String string = "ababa";
        for (int i = 0; i < string.length(); i++){
            insert(string.substring(i));
        }
        System.out.println(countNode(root));
    }
}
