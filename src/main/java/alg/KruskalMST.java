package alg;

import graph.Edge;
import graph.Graph;
import util.UnionFind;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class KruskalMST {

    public static class Result {
        public List<Edge> mstEdges = new ArrayList<>();
        public int totalCost = 0;
        public long operationsCount = 0;
        public double executionTimeMs = 0;
    }

    public static Result run(Graph graph) {
        long startTime = System.nanoTime();
        Result result = new Result();

        List<Edge> edges = new ArrayList<>(graph.edges);

        // Шаг 1: отсортируем рёбра по весу
        edges.sort(Comparator.comparingInt(e -> e.weight));
        result.operationsCount += edges.size(); // считаем сортировку условно

        // Шаг 2: создаём Union-Find
        UnionFind uf = new UnionFind(graph.nodes.size());

        // Шаг 3: перебираем рёбра
        for (Edge edge : edges) {
            result.operationsCount++;
            int u = graph.nodes.indexOf(edge.from);
            int v = graph.nodes.indexOf(edge.to);

            if (uf.union(u, v)) {
                result.mstEdges.add(edge);
                result.totalCost += edge.weight;
            }
        }

        result.operationsCount += uf.operations;
        result.executionTimeMs = (System.nanoTime() - startTime) / 1_000_000.0;

        return result;
    }
}
