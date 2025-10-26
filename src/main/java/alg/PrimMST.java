package alg;

import graph.Edge;
import graph.Graph;

import java.util.*;

public class PrimMST {

    public static class Result {
        public List<Edge> mstEdges = new ArrayList<>();
        public int totalCost = 0;
        public long operationsCount = 0;
        public double executionTimeMs = 0;
    }

    public static Result run(Graph graph) {
        long startTime = System.nanoTime();
        Result result = new Result();

        int n = graph.nodes.size();
        boolean[] inMST = new boolean[n];
        int[] key = new int[n];
        String[] parent = new String[n]; // храним названия узлов

        Arrays.fill(key, Integer.MAX_VALUE);
        key[0] = 0; // стартуем с первой вершины

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(node -> key[graph.nodes.indexOf(node)]));
        pq.add(graph.nodes.get(0));

        while (!pq.isEmpty()) {
            String currNode = pq.poll();
            int u = graph.nodes.indexOf(currNode);

            if (inMST[u]) continue;
            inMST[u] = true;

            if (parent[u] != null) {
                Edge edge = new Edge();
                edge.from = parent[u];
                edge.to = currNode;
                edge.weight = key[u];
                result.mstEdges.add(edge);
                result.totalCost += key[u];
            }

            for (Edge edge : graph.edges) {
                result.operationsCount++;

                if (edge.from.equals(currNode)) {
                    int v = graph.nodes.indexOf(edge.to);

                    if (!inMST[v] && edge.weight < key[v]) {
                        key[v] = edge.weight;
                        parent[v] = currNode;
                        pq.add(edge.to);
                    }
                } else if (edge.to.equals(currNode)) {
                    int v = graph.nodes.indexOf(edge.from);

                    if (!inMST[v] && edge.weight < key[v]) {
                        key[v] = edge.weight;
                        parent[v] = currNode;
                        pq.add(edge.from);
                    }
                }
            }
        }

        result.executionTimeMs = (System.nanoTime() - startTime) / 1_000_000.0;
        return result;
    }
}
