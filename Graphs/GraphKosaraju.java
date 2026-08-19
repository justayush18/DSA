package Graphs;

import java.util.*;

public class GraphKosaraju extends GraphMake {
    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 2, 1));
        graph[0].add(new Edge(0, 3, 1));
        graph[1].add(new Edge(1, 0, 1));
        graph[2].add(new Edge(2, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
    }

    public static void kosa(ArrayList<Edge>[] graph) {
        Stack<Integer> s = new Stack<>();
        boolean[] vis = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++) {
            if (!vis[i]) {
                Util(graph, vis, i, s);
            }
        }
        // step - 2 transpose
        ArrayList<Edge>[] transpose = new ArrayList[graph.length];
        for (int i = 0; i < transpose.length; i++) {
            transpose[i] = new ArrayList<>();
        }

        for (int i = 0; i < graph.length; i++) {
            for (int j = 0; j < graph[i].size(); j++) {
                Edge e = graph[i].get(j);
                transpose[e.dest].add(new Edge(e.dest, e.src, e.weight));
            }
        }
        vis = new boolean[graph.length];
        // step - 3 perform dfs based on Stack Element
        while (!s.isEmpty()){
            int curr = s.pop();
            if (!vis[curr]){
                System.out.print("SCC -> ");
                dfs(transpose, vis, curr);
                System.out.println();
            }
        }
    }
    public static void dfs(ArrayList<Edge>[] graph, boolean[] vis, int curr){
        vis[curr] = true;
        System.out.print(curr + " ");
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!vis[e.dest]) {
                dfs(graph, vis, e.dest);
            }
        }
    }
    public static void Util(ArrayList<Edge>[] graph, boolean[] vis, int curr, Stack<Integer> s) {
        vis[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++) {
            Edge e = graph[curr].get(i);
            if (!vis[e.dest]) {
                Util(graph, vis, e.dest, s);
            }
        }
        s.push(curr);
    }

    public static void main(String[] args) {
        ArrayList<Edge>[] graph = new ArrayList[5];
        create(graph);
        kosa(graph);
    }
}
