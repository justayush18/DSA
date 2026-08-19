package Graphs;

import java.util.ArrayList;

public class GraphTarjanBridge {
    public static class Edge {
        int src, dest;

        public Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    public static void createGraph(ArrayList<Edge>[] graph) {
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
    }

    public static void dfs(ArrayList<Edge>[] graph, int curr, int par, int[] dt, int[] low, boolean[] vis, int time) {
        vis[curr] = true;
        dt[curr] = low[curr] = ++time;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (e.dest != par) {
                if (!vis[e.dest]) {
                    dfs(graph, e.dest, curr, dt, low, vis, time);
                    low[curr] = Math.min(low[curr], low[e.dest]);
                    if(dt[curr] < low[e.dest])
                        System.out.println(curr + "---" + e.dest);
                } else {
                    low[curr] = Math.min(low[curr], dt[e.dest]);
                }
            }
        }
    }
    static int time = 0;
    public static void tarjanBridge(ArrayList<Edge>[] graph) {
        int[] dt = new int[graph.length];
        int[] low = new int[graph.length];
        boolean[] vis = new boolean[graph.length];

        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                dfs(graph, i, -1, dt, low, vis, time);
            }
        }
    }

    public static void main(String[] args) {
        ArrayList<Edge>[] graph = new ArrayList[5];
        createGraph(graph);
        tarjanBridge(graph);
    }
}
