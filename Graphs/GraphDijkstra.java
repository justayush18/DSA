package Graphs;

import java.util.ArrayList;
import java.util.PriorityQueue;

public class GraphDijkstra extends GraphMake {
    public static class Pair implements Comparable<Pair> {
        int node, w;

        public Pair(int node, int w) {
            this.node = node;
            this.w = w;
        }

        public int compareTo(Pair p) {
            return this.w - p.w;
        }
    }

    public static void dijkstra(ArrayList<Edge>[] graph, int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int[] dist = new int[graph.length];
        boolean[] vis = new boolean[graph.length];
        for (int i = 0 ; i< graph.length; i++){
            if (i != src){
                dist[i] = Integer.MAX_VALUE;
            }
        }
        pq.add(new Pair(src, 0));
        while(!pq.isEmpty()){
            Pair curr = pq.remove();
            if (!vis[curr.node]){
                vis[curr.node] = true;
                for (int i = 0; i < graph[curr.node].size(); i++) {
                    Edge e = graph[curr.node].get(i);
                    int u = e.src;
                    int v = e.dest;
                    int w = e.weight;
                    if (dist[u] + w < dist[v]){
                        dist[v] = dist[u]+w;
                        pq.add(new Pair(e.dest, dist[v]));
                    }
                }
            }
        }
        for (int i : dist){
            System.out.print(i + " ");
        }
    }

    public static void main(String[] args) {
        ArrayList<Edge>[] graph = new ArrayList[6];
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }
        graph[0].add(new Edge(0, 1, 2));
        graph[0].add(new Edge(0, 2, 4));
        graph[1].add(new Edge(1, 3, 7));
        graph[1].add(new Edge(1, 2, 1));
        graph[2].add(new Edge(2, 4, 3));
        graph[3].add(new Edge(3, 5, 1));
        graph[4].add(new Edge(4, 5, 5));
        graph[4].add(new Edge(4, 3, 2));

        dijkstra(graph, 1);
    }
}
