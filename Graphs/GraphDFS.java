package Graphs;

import java.util.*;

public class GraphDFS extends GraphMake {

    public static void DfsUtil(ArrayList<Edge>[] graph, boolean[] arr, int curr){
        // this is first function for me where I didn't see base case
        System.out.print(curr + " ");
        arr[curr] = true;
        for (int i = 0; i < graph[curr].size(); i++){
            Edge e = graph[curr].get(i);
            if (!arr[e.dest]){
                DfsUtil(graph, arr, e.dest);
            }
        }
    }

    public static void DFS(ArrayList<Edge>[] graph){
        // this is useful when we have connected components
        boolean[] vis = new boolean[graph.length];
        for (int i = 0; i < graph.length; i++){
            if (!vis[i]){
                DfsUtil(graph, vis, i);
            }
        }
    }

    public static void main(String[] args) {
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        create(graph);
        DFS(graph);

    }
}
