package app;

import alg.KruskalMST;
import alg.PrimMST;
import graph.Graph;
import graph.InputData;
import io.JsonIO;

import java.io.File;
import java.util.*;

public class Main {

    public static void main(String[] args) throws Exception {

        String inputPath = "src/main/resources/ass_3_input.json";
        String outputPath = "output/ass_3_output.json";

        InputData inputData = JsonIO.readInput(inputPath);

        Map<String, Object> finalOutput = new LinkedHashMap<>();
        List<Object> resultsList = new ArrayList<>();

        for (Graph graph : inputData.graphs) {

            Map<String, Object> graphResult = new LinkedHashMap<>();
            graphResult.put("graph_id", graph.id);

            // Input stats
            Map<String, Object> inputStats = new LinkedHashMap<>();
            inputStats.put("vertices", graph.nodes.size());
            inputStats.put("edges", graph.edges.size());
            graphResult.put("input_stats", inputStats);

            // Run Prim
            PrimMST.Result primResult = PrimMST.run(graph);
            Map<String, Object> primOutput = new LinkedHashMap<>();
            primOutput.put("mst_edges", primResult.mstEdges);
            primOutput.put("total_cost", primResult.totalCost);
            primOutput.put("operations_count", primResult.operationsCount);
            primOutput.put("execution_time_ms", primResult.executionTimeMs);
            graphResult.put("prim", primOutput);

            // Run Kruskal
            KruskalMST.Result kruskalResult = KruskalMST.run(graph);
            Map<String, Object> kruskalOutput = new LinkedHashMap<>();
            kruskalOutput.put("mst_edges", kruskalResult.mstEdges);
            kruskalOutput.put("total_cost", kruskalResult.totalCost);
            kruskalOutput.put("operations_count", kruskalResult.operationsCount);
            kruskalOutput.put("execution_time_ms", kruskalResult.executionTimeMs);
            graphResult.put("kruskal", kruskalOutput);

            resultsList.add(graphResult);
        }

        finalOutput.put("results", resultsList);

        // Create output folder if missing
        File out = new File("output");
        if (!out.exists()) out.mkdir();

        // Save output JSON
        io.JsonIO.writeObject(outputPath, finalOutput);

        System.out.println("✅ Done! Output saved to: " + outputPath);
    }
}
