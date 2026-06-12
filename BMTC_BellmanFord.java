import java.util.*;

class Edge {
    int u, v, weight;
    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.weight = w;
    }
}

public class BMTCBellmanFord {
    static void bellmanFord(int n, List<Edge> edges, int source) {
        int[] dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[source] = 0;

        // Relax edges V-1 times
        for (int i = 0; i < n - 1; i++) {
            for (Edge e : edges) {
                if (dist[e.u] != Integer.MAX_VALUE && dist[e.u] + e.weight < dist[e.v]) {
                    dist[e.v] = dist[e.u] + e.weight;
                }
            }
        }

        // Check for negative cycles
        for (Edge e : edges) {
            if (dist[e.u] != Integer.MAX_VALUE && dist[e.u] + e.weight < dist[e.v]) {
                System.out.println("Negative cycle detected!");
                return;
            }
        }

        // Print shortest distances
        System.out.println("Shortest distances from source hub (MJC):");
        for (int i = 0; i < n; i++) {
            System.out.println("Hub " + i + " = " + (dist[i] == Integer.MAX_VALUE ? "INF" : dist[i]));
        }
    }

    public static void main(String[] args) {
        int n = 7; // hubs
        List<Edge> edges = new ArrayList<>();

        // Example BMTC bus-route edges (replace with actual exam data if needed)
        edges.add(new Edge(0, 1, 7));   // MJC -> KEM
        edges.add(new Edge(0, 2, 10));  // MJC -> JAY
        edges.add(new Edge(1, 3, 9));   // KEM -> BTM
        edges.add(new Edge(2, 3, 2));   // JAY -> BTM
        edges.add(new Edge(2, 4, 1));   // JAY -> WHF
        edges.add(new Edge(3, 5, 4));   // BTM -> HSR
        edges.add(new Edge(4, 5, 6));   // WHF -> HSR
        edges.add(new Edge(4, 6, -3));  // WHF -> MRT (negative edge!)
        edges.add(new Edge(5, 6, 5));   // HSR -> MRT
        edges.add(new Edge(1, 4, 3));   // KEM -> WHF
        edges.add(new Edge(3, 6, 8));   // BTM -> MRT

        bellmanFord(n, edges, 0); // source hub = MJC (0)
    }
}
