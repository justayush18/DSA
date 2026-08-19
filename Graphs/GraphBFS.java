package Graphs;

import java.util.*;

public class GraphBFS extends GraphMake {

    public static void BFSUtil(ArrayList<Edge>[] graph,  boolean[] v) {
        Queue<Integer> q = new LinkedList<>();

        q.add(0);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!v[curr]) {
                v[curr] = true;
                System.out.print(curr + " ");
                for (int i = 0; i < graph[curr].size(); i++) {
                    Edge e = graph[curr].get(i);
                    q.add(e.dest);
                }
            }
        }
    }
    public static void BFS(ArrayList<Edge>[] graph){
        boolean[] arr = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++){
            if (!arr[i]){
                BFSUtil(graph, arr);
            }
        }
    }

    public static void main(String[] args) {
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        create(graph);
        BFS(graph);
    }
}
