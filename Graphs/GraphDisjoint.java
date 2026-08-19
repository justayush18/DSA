package Graphs;

public class GraphDisjoint {
    static int n = 7;
    public static int[] par = new int[n];
    //rank = Approximate height of the tree represented by a root node
    public static int[] rank = new int[n];

    public static void init() {
        for (int i = 0; i < par.length; i++) {
            par[i] = i;
        }
    }

    public static int find(int i) {
        if (i == par[i]) {
            return i;
        }
        return par[i] = find(par[i]);
    }
    public static void union(int x, int y){
        int parA = find(x);
        int parB = find(y);
        if(rank[parA] == rank[parB]){
            par[parB] = parA;
            rank[parA]++;
        } else if (rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else{
            par[parB] = parA;
        }
    }

    public static void main(String[] args) {
        init();
        union(1, 2);
        union(3, 4);
        union(2, 4);
        union(5, 6);
        union(4, 6);

        System.out.println(find(1));
        System.out.println(find(2));
        System.out.println(find(3));
        System.out.println(find(5));
        System.out.println(find(6));
    }
}
