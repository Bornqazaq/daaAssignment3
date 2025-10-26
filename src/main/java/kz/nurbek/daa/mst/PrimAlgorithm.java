package kz.nurbek.daa.mst;

import java.util.*;

public class PrimAlgorithm {
    private int operationCount = 0; // счётчик операций

    public Result runPrim(Graph graph) {
        long startTime = System.nanoTime();

        List<Edge> mstEdges = new ArrayList<>();
        Set<String> visited = new HashSet<>();

        // строим список смежности
        Map<String, List<Edge>> adj = graph.buildAdjacencyList();

        // начинаем с первой вершины
        String start = graph.getVertices().get(0);
        visited.add(start);

        PriorityQueue<Edge> pq = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));
        pq.addAll(adj.get(start));

        while (!pq.isEmpty() && mstEdges.size() < graph.getVertexCount() - 1) {
            operationCount++;
            Edge edge = pq.poll();
            String next = edge.getTo();

            if (!visited.contains(next)) {
                visited.add(next);
                mstEdges.add(edge);
                for (Edge e : adj.get(next)) {
                    if (!visited.contains(e.getTo())) {
                        pq.add(e);
                    }
                }
            }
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

    // внутренний класс для возврата результата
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