package Graphs;

import java.util.ArrayList;

public class GraphHasPath extends GraphMake {
    public static boolean hasPath(ArrayList<Edge>[] graph, int src, int dest, boolean[] arr) {
        // this is first function for me where I didn't see base case
        if (src == dest) return true;
        arr[src] = true;
        for (int i = 0; i < graph[src].size(); i++) {
            Edge e = graph[src].get(i);
            if (!arr[e.dest] && hasPath(graph, e.dest, dest, arr)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int v = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[v];
        create(graph);
        System.out.println(hasPath(graph, 0, 5,new boolean[v]));
    }
}
