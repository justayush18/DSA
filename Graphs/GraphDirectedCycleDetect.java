package Graphs;

import java.util.ArrayList;

public class GraphDirectedCycleDetect {
    public static class Edge {
        int src;
        int dest;

        public Edge(int s, int d) {
            src = s;
            dest = d;
        }
    }

    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[1].add(new Edge(1, 0));
        graph[0].add(new Edge(0, 2));
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 0));
    }

    public static boolean isCycle(ArrayList<Edge>[] graph) {
        boolean[] v = new boolean[graph.length];
        boolean[] s = new boolean[v.length];

        for (int i = 0; i < graph.length; i++) {
            if (!v[i]) {
                if (isCycleUtil(graph, v, s, i)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isCycleUtil(ArrayList<Edge>[] graph, boolean[] v, boolean[] s, int curr) {
        v[curr] = true;
        s[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (s[e.dest]) { // means neighbor is already visited
                return true;
            } else if (!v[e.dest] && isCycleUtil(graph, v, s, e.dest)) {
                return true;
            }
        }
        s[curr] = false;
        return false;
    }

    public static void main(String[] args) {
        int s = 4;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[s];
        create(graph);
        System.out.println(isCycle(graph));
    }
}
