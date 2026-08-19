package Graphs;

import java.util.ArrayList;
import java.util.Stack;

public class GraphTopoDFS {
    public static class Edge {
        int s, d;

        public Edge(int s, int d) {
            this.s = s;
            this.d = d;
        }
    }

    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void topo(ArrayList<Edge>[] graph) {
        boolean[] v = new boolean[graph.length];
        Stack<Integer> s = new Stack<>();
        for (int i = 0; i < graph.length; i++) {
            if (!v[i]) {
                topoUtil(graph, v, s, i);
            }
        }
        while (!s.isEmpty()) {
            System.out.print(s.pop() + " ");
        }
    }

    public static void topoUtil(ArrayList<Edge>[] graph, boolean[] v, Stack<Integer> s, int curr) {
        v[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!v[e.d]){
                topoUtil(graph, v, s, e.d);
            }
        }
        s.push(curr);
    }

    public static void main(String[] args) {
        int s = 6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[s];
        create(graph);
        topo(graph);
    }
}
