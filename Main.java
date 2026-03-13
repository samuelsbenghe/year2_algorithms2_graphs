public class Main {
    public static void main(String[] args) {

        Graph g = new Graph();

        // Add vertices
        g.addVertex("A");
        g.addVertex("B");
        g.addVertex("C");
        g.addVertex("D");

        // Add edges
        g.addEdge("A", "B", 4);
        g.addEdge("A", "C", 3);
        g.addEdge("B", "C", 1);
        g.addEdge("B", "D", 2);
        g.addEdge("C", "D", 5);

        System.out.println("Graph created.");
        // Print vertices and edges
        for (Vertex v : g.vlist) {
            System.out.println("Vertex: " + v.name);
            for (Edge e : v.adjlist) {
                System.out.println("  Edge: " + e.from.name + " - " + e.to.name + " (weight: " + e.weight + ")");
            }
        }

        // Run MST
        Graph mst = g.MST();

        System.out.println("MST computed.");
        System.out.println("MST Cost: " + mst.MSTCost());

        for (Vertex v : mst.vlist) {
            System.out.println("Vertex: " + v.name);
            for (Edge e : v.adjlist) {
                System.out.println("  Edge: " + e.from.name + " - " + e.to.name + " (weight: " + e.weight + ")");
            }
        }
    }
}