package kz.nurbek.daa.mst;

import java.util.*;

public class KruskalAlgorithm {
    private int operationCount = 0;

    public Result runKruskal(Graph graph) {
        long startTime = System.nanoTime();

        List<Edge> edges = new ArrayList<>(graph.getEdges());
        Collections.sort(edges);

        Map<String, String> parent = new HashMap<>();
        for (String v : graph.getVertices()) {
            parent.put(v, v);
        }

        List<Edge> mstEdges = new ArrayList<>();

        for (Edge edge : edges) {
            operationCount++;
            String root1 = find(parent, edge.getFrom());
            String root2 = find(parent, edge.getTo());

            if (!root1.equals(root2)) {
                mstEdges.add(edge);
                parent.put(root1, root2);
            }

            if (mstEdges.size() == graph.getVertexCount() - 1)
                break;
        }

        long endTime = System.nanoTime();
        double executionTimeMs = (endTime - startTime) / 1_000_000.0;
        int totalCost = mstEdges.stream().mapToInt(Edge::getWeight).sum();

        return new Result(
                mstEdges,
                totalCost,
                graph.getVertexCount(),
                graph.getEdgeCount(),
                operationCount,
                executionTimeMs
        );
    }

    private String find(Map<String, String> parent, String node) {
        operationCount++;
        if (!parent.get(node).equals(node)) {
            parent.put(node, find(parent, parent.get(node)));
        }
        return parent.get(node);
    }

    // класс результата (тот же формат, что и в PrimAlgorithm)
    public static class Result {
        private final List<Edge> mstEdges;
        private final int totalCost;
        private final int vertexCount;
        private final int edgeCount;
        private final int operationCount;
        private final double executionTimeMs;

        public Result(List<Edge> mstEdges, int totalCost, int vertexCount, int edgeCount,
                      int operationCount, double executionTimeMs) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.vertexCount = vertexCount;
            this.edgeCount = edgeCount;
            this.operationCount = operationCount;
            this.executionTimeMs = executionTimeMs;
        }

        public List<Edge> getMstEdges() {
            return mstEdges;
        }

        public int getTotalCost() {
            return totalCost;
        }

        public int getVertexCount() {
            return vertexCount;
        }

        public int getEdgeCount() {
            return edgeCount;
        }

        public int getOperationCount() {
            return operationCount;
        }

        public double getExecutionTimeMs() {
            return executionTimeMs;
        }
    }
}