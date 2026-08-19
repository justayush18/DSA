package Trie;

public class TrieImplementation {
    public static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
    }

    public static Node root = new Node();

    public static void insert(String str) {
        Node curr = root;
        for (int i = 0; i < str.length(); i++) {
            // fetch idx
            int idx = str.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            // no else because we should move after insert at one level
            curr = curr.children[idx];

        }
        curr.eow = true;
    }

    public static boolean search(String target){
        Node curr = root;
        for (int i = 0; i < target.length(); i++) {
            // fetch idx
            int idx = target.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                return false;
            }
            // no else because we should move after insert at one level
            curr = curr.children[idx];

        }
        return curr.eow == true;
    }

    public static boolean wordBreak(String key){
        if (key.isEmpty()) return true;

        for (int i = 1; i <= key.length(); i++){
            if (search(key.substring(0, i)) && wordBreak(key.substring(i))){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        String[] str = {"i", "like", "sam", "samsung", "the", "thee" };
        for (String s : str){
            insert(s);
        }
        //System.out.println(search("theee"));
        //System.out.println(wordBreak("ilikesamsung"));

    }
}
