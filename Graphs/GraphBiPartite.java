package Graphs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class GraphBiPartite {
    public static class Edge {
        int src;
        int dest;
        //int weight;

        public Edge(int s, int d) {
            src = s;
            dest = d;
            //weight = w;
        }
    }

    // We use the array index to represent each vertex, and each index stores an ArrayList of Edge objects.
    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //means Vertex 0 has two outgoing edges and same for others
        graph[0].add(new Edge(0, 1));
        graph[1].add(new Edge(1, 0));
        // 0-1
        // components 2
        graph[2].add(new Edge(2, 3));
        graph[3].add(new Edge(3, 2));
        //2-3
        // component 3
        //4-5-6
        graph[4].add(new Edge(4,5));
        graph[4].add(new Edge(4,6));
        graph[5].add(new Edge(5,4));
        graph[5].add(new Edge(5,6));
        graph[6].add(new Edge(6,5));
        graph[6].add(new Edge(6,4));
    }

    public static boolean isBiPartite(ArrayList<Edge>[] graph) {
        int[] color = new int[graph.length];
        Arrays.fill(color, -1);
        for (int i = 0; i < graph.length; i++) {
            if (color[i] == -1) {
                if (!isBiPartiteUtil(graph, color, i)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean isBiPartiteUtil(ArrayList<Edge>[] graph, int[] color, int i) {
        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        color[i] = 0; // y
        while (!q.isEmpty()) {
            int curr = q.remove();
            for (int j = 0; j < graph[curr].size(); j++) {
                Edge e = graph[curr].get(j);
                if (color[e.dest] == -1) {
                    color[e.dest] = color[curr] == 0 ? 1 : 0;
                    q.add(e.dest);
                } else if (color[e.dest] == color[curr]) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int size = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[size];
        create(graph);
        System.out.println(isBiPartite(graph));
    }
}
