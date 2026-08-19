package Graphs;

import java.util.ArrayList;
import java.util.Collections;

public class GraphKruskal {
    public static class Edge implements Comparable<Edge> {
        int s, d, w;

        public Edge(int s, int d, int w) {
            this.s = s;
            this.d = d;
            this.w = w;
        }

        public int compareTo(Edge e) {
            return this.w - e.w;
        }
    }

    static int n = 4;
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

    public static void union(int x, int y) {
        int parA = find(x);
        int parB = find(y);
        if (rank[parA] == rank[parB]) {
            par[parB] = parA;
            rank[parA]++;
        } else if (rank[parA] < rank[parB]) {
            par[parA] = parB;
        } else {
            par[parB] = parA;
        }
    }

    public static void create(ArrayList<Edge> edges) {
        edges.add(new Edge(0, 1, 10));
        edges.add(new Edge(2, 3, 50));
        edges.add(new Edge(1, 3, 40));
        edges.add(new Edge(0, 2, 15));
        edges.add(new Edge(0, 3, 30));
    }

    public static void kruskal(ArrayList<Edge> edges) {
        Collections.sort(edges);
        int mstCount = 0;
        int count = 0;
        for (int i = 0; i < edges.size() && count < n-1; i++) {
            Edge e = edges.get(i);
            int a = find(e.s);
            int b = find(e.d);
            if (a != b) {
                union(e.s, e.d);
                mstCount += e.w;
                count++;
            }
        }
        System.out.println(mstCount);
    }

    public static void main(String[] args) {
        init();
        ArrayList<Edge> edges = new ArrayList<>();
        create(edges);
        kruskal(edges);
    }
}
