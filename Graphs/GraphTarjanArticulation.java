package Graphs;

import java.util.*;

public class GraphTarjanArticulation {
    public static class Edge {
        int src, dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1));
        graph[0].add(new Edge(0, 2));
        graph[0].add(new Edge(0, 3));
        graph[1].add(new Edge(1, 0));
        graph[1].add(new Edge(1, 2));
        graph[2].add(new Edge(2, 0));
        graph[2].add(new Edge(2, 1));
        graph[3].add(new Edge(3, 0));
        graph[3].add(new Edge(3, 4));
        graph[4].add(new Edge(4, 3));
    }

    static int time = 0;

    public static void dfs(ArrayList<Edge>[] graph, int[] dt, int[] low, boolean[] vis, int curr, int par) {
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;
        int child = 0;

        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (par == e.dest) {
                continue;
            }
            if (!vis[e.dest]) {
                child++;
                dfs(graph, dt, low, vis, e.dest, e.src);
                low[curr] = Math.min(low[curr], low[e.dest]);
                if (par != -1 && dt[e.src] <= low[e.dest]) {
                    System.out.println("Articulation Point is : " + e.src);
                }
            } else {
                low[curr] = Math.min(low[curr], dt[e.dest]);
            }
        }
        if (par == -1 && child > 1) {
            System.out.println("Articulation Point is : " + curr);
        }
    }

    public static void articulationPoints(ArrayList<Edge>[] graph) {
        int len = graph.length;
        int[] dt = new int[len];
        int[] low = new int[len];
        boolean[] vis = new boolean[len];

        for (int i = 0; i < len; i++) {
            if (!vis[i]) {
                dfs(graph, dt, low, vis, i, -1);
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Edge>[] graph = new ArrayList[5];
        create(graph);
        articulationPoints(graph);
    }
}
