import java.util.*;

class PrimMST {

    // Edge class to store the information of edges (vertex, weight)
    static class Edge {
        int vertex;
        int weight;

        // Constructor for Edge class
        public Edge(int vertex, int weight) {
            this.vertex = vertex;
            this.weight = weight;
        }
    }

    // The PriorityQueue will compare based on the edge's weight (min-heap)
    static class EdgeComparator implements Comparator<Edge> {
        public int compare(Edge e1, Edge e2) {
            return Integer.compare(e1.weight, e2.weight);
        }
    }

    // Function to implement Prim's Algorithm to find the MST
    public static void primsAlgorithm(int numVertices, List<List<Edge>> graph) {
        boolean[] inMST = new boolean[numVertices]; // To track the vertices that are in MST
        int[] key = new int[numVertices];           // To store the minimum weight edge for each vertex
        int[] parent = new int[numVertices];        // To store the parent of each vertex in MST

        // Priority Queue to store edges (min-heap based on edge weight)
        PriorityQueue<Edge> pq = new PriorityQueue<>(new EdgeComparator());

        // Initialize key values to infinity and parent values to -1
        Arrays.fill(key, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);

        // Start with vertex 0 (can be any vertex)
        key[0] = 0;

        // Add the first vertex to the priority queue
        pq.offer(new Edge(0, 0));

        while (!pq.isEmpty()) {
            // Extract the vertex with the minimum key value
            Edge edge = pq.poll();
            int u = edge.vertex;  // Vertex being added to the MST

            if (inMST[u]) continue;  // Skip if the vertex is already included in MST
            inMST[u] = true;  // Mark the vertex as included in MST

            // Process all the adjacent vertices of the current vertex u
            for (Edge adj : graph.get(u)) {
                int v = adj.vertex;
                int weight = adj.weight;

                // If vertex v is not in MST and the edge weight is less than the current key value
                if (!inMST[v] && weight < key[v]) {
                    key[v] = weight;
                    parent[v] = u;

                    // Add the updated edge to the priority queue
                    pq.offer(new Edge(v, key[v]));
                }
            }
        }

        // Print the constructed MST
        printMST(parent, numVertices, graph);
    }

    // Function to print the MST
    public static void printMST(int[] parent, int numVertices, List<List<Edge>> graph) {
        int totalWeight = 0;
        System.out.println("Edge \tWeight");
        for (int i = 1; i < numVertices; i++) {
            int u = parent[i];
            int v = i;
            int weight = 0;

            // Find the weight of the edge (u, v)
            for (Edge e : graph.get(u)) {
                if (e.vertex == v) {
                    weight = e.weight;
                    break;
                }
            }

            System.out.println(u + " - " + v + " \t" + weight);
            totalWeight += weight;
        }
        System.out.println("Total weight of MST: " + totalWeight);
    }

    // Main function to run the Prim's Algorithm
    public static void main(String[] args) {
        int numVertices = 5;  // Example with 5 vertices

        // Create the graph as an adjacency list
        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < numVertices; i++) {
            graph.add(new ArrayList<>());
        }

        // Add edges to the graph (undirected graph)
        graph.get(0).add(new Edge(1, 2));        //3, 6<--0, 2-->1, 2-->2, 3
        graph.get(0).add(new Edge(3, 6));
        graph.get(1).add(new Edge(0, 2));
        graph.get(1).add(new Edge(2, 3));
        graph.get(1).add(new Edge(3, 8));
        graph.get(2).add(new Edge(1, 3));
        graph.get(2).add(new Edge(3, 7));
        graph.get(3).add(new Edge(0, 6));
        graph.get(3).add(new Edge(1, 8));
        graph.get(3).add(new Edge(2, 7));

        // Call Prim's algorithm to find the MST
        primsAlgorithm(numVertices, graph);
    }
}

