import java.util.ArrayList;

public class Graph {
    public ArrayList<Vertex> vlist;

    public Graph() {
        this.vlist = new ArrayList<>();
    }

    public void addVertex(String name) {
        if (getVertex(name) == null) {
            vlist.add(new Vertex(name));
        }
    }

    public Vertex getVertex(String name) {
        for (Vertex v : vlist) {
            if (v.name == null ? name == null : v.name.equals(name)) {
                return v;
            }
        }
        return null;
    }

    public void addEdge(String from, String to, int weight) {
        Vertex vFrom = getVertex(from);
        Vertex vTo = getVertex(to);

        if (vFrom == null || vTo == null) {
            throw new Error("Either from or to vertex are null.");
        }

        Edge newEdge = new Edge(vFrom, vTo, weight);
        vFrom.adjlist.add(newEdge);
        vTo.adjlist.add(newEdge);
    }

    public Edge getEdge(String from, String to) {
        Vertex vFrom = getVertex(from);
        Vertex vTo = getVertex(to);

        if (vFrom == null || vTo == null) {
            return null;
        }

        for (Edge e : vFrom.adjlist) {
            if ((e.from == vFrom && e.to == vTo) || (e.from == vTo && e.to == vFrom)) {
                return e;
            }
        }

        return null;
    }

    public int MSTCost() {
        Graph T = MST();
        if (T.vlist.isEmpty()) {
            return 0;
        }
        if (T.vlist.size() == 1) {
            return 0;
        }
        int cost = 0;
        ArrayList<String> visitedEdges = new ArrayList<>();
        for (Vertex v : T.vlist) {
            for (Edge e : v.adjlist) {
                String edgeKey = e.from.name + "-" + e.to.name;
                String edgeKeyBackwards = e.to.name + "-" + e.from.name;
                if (!visitedEdges.contains(edgeKey) && !visitedEdges.contains(edgeKeyBackwards)) {
                    cost += e.weight;
                    visitedEdges.add(edgeKey);
                    visitedEdges.add(edgeKeyBackwards);
                }
            }
        }
        return cost;
    }

    public Graph MST() {
        Graph G = this;
        if (G.vlist.isEmpty()) {
            return new Graph();
        }
        // make a new graph with one Vertex from original graph.
        Graph T = new Graph();
        T.addVertex(G.vlist.get(0).name);
        while (T.vlist.size() < G.vlist.size()) {
            // Store all edges that connect a node inside T to a node outside T
            ArrayList<Edge> eList = new ArrayList<>();
            for (Vertex vT : T.vlist) {
                Vertex vG = G.getVertex(vT.name);

                for (Edge e : vG.adjlist) {
                    Vertex outside = (e.from == vG) ? e.to : e.from;

                    if (T.getVertex(outside.name) == null) {
                        if (!eList.contains(e)) {
                            eList.add(e);
                        }
                    }
                }
            }
            // sort edges ascending by weight
            System.out.println(eList);
            eList.sort((e1, e2) -> Integer.compare(e1.weight, e2.weight));
            Edge newEdge = eList.get(0);
            Vertex newVertex;
            Vertex newFrom = newEdge.from;
            Vertex newTo = newEdge.to;
            // Check the edge vertexes to see which is the one to add to T.
            if (T.getVertex(newFrom.name) == null) {
                newVertex = newFrom;
            } else {
                newVertex = newTo;
            }
            // Add the new vertex
            T.addVertex(newVertex.name);
            // Add the edge connecting the 2 vertexes with shortest weight.
            T.addEdge(newEdge.from.name, newEdge.to.name, newEdge.weight);
        }
        return T;
    }

    public int SPCost(String from, String to) {
        return 0;
    }

    public Graph SP(String from, String to) {
        return null;
    }
}