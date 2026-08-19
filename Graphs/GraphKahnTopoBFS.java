package Graphs;

import java.util.*;

public class GraphKahnTopoBFS {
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
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 1));
        graph[4].add(new Edge(4, 0));
        graph[4].add(new Edge(4, 1));
        graph[5].add(new Edge(5, 0));
        graph[5].add(new Edge(5, 2));
    }

    public static void calculateInDegree(ArrayList<Edge>[] graph, int[] degree) {
        for (int i = 0; i < graph.length; i++) {
            for (int v = 0; v < graph[i].size(); v++) {
                Edge e = graph[i].get(v);
                degree[e.dest]++;
            }
        }
    }

    public static void topo(ArrayList<Edge>[] graph) {
        int[] degree = new int[graph.length];
        calculateInDegree(graph, degree);
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < degree.length; i++){
            if (degree[i] == 0) {
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr = q.remove();
            System.out.print(curr + " ");
            for (int i = 0; i < graph[curr].size(); i++){
                Edge e = graph[curr].get(i);
                degree[e.dest]--;
                if (degree[e.dest] == 0){
                    q.add(e.dest);
                }
            }
        }
    }

    public static void main(String[] args) {
        int s = 6;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[s];
        create(graph);
        topo(graph);
    }
}
