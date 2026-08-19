package Graphs;

import java.util.ArrayList;

public class GraphMake {
    public static class Edge {
        public int src;
        public int dest;
        public int weight;

        public Edge(int s, int d, int w) {
            src = s;
            dest = d;
            weight = w;
        }
    }
// We use the array index to represent each vertex, and each index stores an ArrayList of Edge objects.
    public static void create(ArrayList<Edge>[] graph) {
        for (int i = 0; i < graph.length; i++) {
            graph[i] = new ArrayList<>();
        }

        //means Vertex 0 has two outgoing edges and same for others

        //0
        graph[0].add(new Edge(0, 1, 1));
        graph[0].add(new Edge(0, 2, 1));
        //1
        graph[1].add(new Edge(1, 0, 1));
        graph[1].add(new Edge(1, 3, 1));
        //3
        graph[3].add(new Edge(3, 1, 1));
        graph[3].add(new Edge(3, 4, 1));
        graph[3].add(new Edge(3, 5, 1));
        //4
        graph[4].add(new Edge(4, 2, 1));
        graph[4].add(new Edge(4, 3, 1));
        graph[4].add(new Edge(4, 5, 1));
        //2
        graph[2].add(new Edge(2, 0, 1));
        graph[2].add(new Edge(2, 4, 1));
        //5
        graph[5].add(new Edge(5, 3, 1));
        graph[5].add(new Edge(5, 4, 1));
        graph[5].add(new Edge(5, 6, 1));
        //6
        graph[6].add(new Edge(6, 5, 1));

    }

    public static void main(String[] args) {
        int V = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] graph = new ArrayList[V];
        create(graph);

        //I've to print neighbor of 2
        for (int i = 0; i < graph[6].size(); i++) {
            Edge e = graph[6].get(i);
            System.out.println(e.dest);
        }
    }
}
