package kz.nurbek.daa.mst;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            // Путь к входному JSON
            InputStream inputStream = Main.class.getResourceAsStream("/input.json");
            if (inputStream == null) {
                System.out.println("❌ input.json not found in resources!");
                return;
            }

            // Читаем JSON
            Reader reader = new InputStreamReader(inputStream);
            Gson gson = new Gson();
            JsonObject root = gson.fromJson(reader, JsonObject.class);
            JsonArray graphsArray = root.getAsJsonArray("graphs");

            List<JsonObject> results = new ArrayList<>();

            for (JsonElement graphElem : graphsArray) {
                JsonObject graphObj = graphElem.getAsJsonObject();

                int id = graphObj.get("id").getAsInt();

                // вершины
                List<String> nodes = new ArrayList<>();
                for (JsonElement e : graphObj.getAsJsonArray("nodes")) {
                    nodes.add(e.getAsString());
                }

                // рёбра
                List<Edge> edges = new ArrayList<>();
                for (JsonElement e : graphObj.getAsJsonArray("edges")) {
                    JsonObject edgeObj = e.getAsJsonObject();
                    String from = edgeObj.get("from").getAsString();
                    String to = edgeObj.get("to").getAsString();
                    int weight = edgeObj.get("weight").getAsInt();
                    edges.add(new Edge(from, to, weight));
                }

                Graph graph = new Graph(nodes, edges);

                // запустить алгоритмы
                PrimAlgorithm primAlg = new PrimAlgorithm();
                PrimAlgorithm.Result primResult = primAlg.runPrim(graph);

                KruskalAlgorithm kruskalAlg = new KruskalAlgorithm();
                KruskalAlgorithm.Result kruskalResult = kruskalAlg.runKruskal(graph);

                // собрать результаты
                JsonObject outputObj = new JsonObject();
                outputObj.addProperty("graph_id", id);

                JsonObject inputStats = new JsonObject();
                inputStats.addProperty("vertices", graph.getVertexCount());
                inputStats.addProperty("edges", graph.getEdgeCount());
                outputObj.add("input_stats", inputStats);

                outputObj.add("prim", buildResultJson(primResult));
                outputObj.add("kruskal", buildResultJson(kruskalResult));

                results.add(outputObj);
            }

            // сохранить JSON
            JsonObject finalOutput = new JsonObject();
            JsonArray resultsArray = new JsonArray();
            for (JsonObject r : results) resultsArray.add(r);
            finalOutput.add("results", resultsArray);

            try (FileWriter writer = new FileWriter("output.json")) {
                gson.toJson(finalOutput, writer);
            }

            System.out.println("✅ Results written to output.json");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static JsonObject buildResultJson(PrimAlgorithm.Result result) {
        JsonObject obj = new JsonObject();

        JsonArray mstEdges = new JsonArray();
        for (Edge e : result.getMstEdges()) {
            JsonObject edgeObj = new JsonObject();
            edgeObj.addProperty("from", e.getFrom());
            edgeObj.addProperty("to", e.getTo());
            edgeObj.addProperty("weight", e.getWeight());
            mstEdges.add(edgeObj);
        }

        obj.add("mst_edges", mstEdges);
        obj.addProperty("total_cost", result.getTotalCost());
        obj.addProperty("operations_count", result.getOperationCount());
        obj.addProperty("execution_time_ms", result.getExecutionTimeMs());

        return obj;
    }

    private static JsonObject buildResultJson(KruskalAlgorithm.Result result) {
        JsonObject obj = new JsonObject();

        JsonArray mstEdges = new JsonArray();
        for (Edge e : result.getMstEdges()) {
            JsonObject edgeObj = new JsonObject();
            edgeObj.addProperty("from", e.getFrom());
            edgeObj.addProperty("to", e.getTo());
            edgeObj.addProperty("weight", e.getWeight());
            mstEdges.add(edgeObj);
        }

        obj.add("mst_edges", mstEdges);
        obj.addProperty("total_cost", result.getTotalCost());
        obj.addProperty("operations_count", result.getOperationCount());
        obj.addProperty("execution_time_ms", result.getExecutionTimeMs());

        return obj;
    }
}