package Trie;

public class TrieLWAP {
    //longest word with all prefix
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

    public static String ans = " ";

    public static void longestWord(Node root, StringBuilder sb) {
        if (root == null) return;
        for (int i = 0; i < 26; i++) {
            if (root.arr[i] != null && root.arr[i].eow) {
                char ch = (char) (i + 'a');
                sb.append(ch);
                if (sb.length() > ans.length()) {
                    ans = sb.toString();
                }
                longestWord(root.arr[i], sb);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }

    public static void main(String[] args) {
        String[] str = {"a", "banana", "app", "appl", "ap", "apply", "apple"};
        for (String string : str) {
            insert(string);
        }
        longestWord(root, new StringBuilder());
        System.out.println(ans);
    }
}
