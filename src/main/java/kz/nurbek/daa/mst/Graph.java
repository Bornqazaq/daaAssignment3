package kz.nurbek.daa.mst;

import java.util.*;

public class Graph {
    private final List<String> vertices;
    private final List<Edge> edges;

    public Graph(List<String> vertices, List<Edge> edges) {
        this.vertices = vertices;
        this.edges = edges;
    }

    public List<String> getVertices() {
        return vertices;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public int getVertexCount() {
        return vertices.size();
    }

    public int getEdgeCount() {
        return edges.size();
    }

    public Map<String, List<Edge>> buildAdjacencyList() {
        Map<String, List<Edge>> adjacencyList = new HashMap<>();
        for (String vertex : vertices) {
            adjacencyList.put(vertex, new ArrayList<>());
        }
        for (Edge e : edges) {
            adjacencyList.get(e.getFrom()).add(e);
            adjacencyList.get(e.getTo()).add(new Edge(e.getTo(), e.getFrom(), e.getWeight()));
        }
        return adjacencyList;
    }
}