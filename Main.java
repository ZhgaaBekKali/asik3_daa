package Asik3_daa;

import java.io.IOException;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== MST Algorithm Comparison ===");

        SimpleTestRunner.runAllTests();

        try {
            processGraphs();
        } catch (IOException e) {
            System.err.println("Error processing graphs: " + e.getMessage());
            System.out.println("Make sure the 'data' folder exists with 'input.json' file");
        }
    }

    private static void processGraphs() throws IOException {
        System.out.println("\n=== Processing Graph Files ===");

        List<SimpleJSONProcessor.GraphData> graphsData = SimpleJSONProcessor.readInputFile("src/Asik3_daa/data/input.json");
        List<SimpleJSONProcessor.ResultData> results = new ArrayList<>();

        for (SimpleJSONProcessor.GraphData graphData : graphsData) {
            System.out.println("Processing Graph " + graphData.id +
                    " (V=" + graphData.nodes.size() +
                    ", E=" + graphData.edges.size() + ")");

            Graph graph = new Graph();
            for (String node : graphData.nodes) {
                graph.addVertex(node);
            }
            for (SimpleJSONProcessor.EdgeData edgeData : graphData.edges) {
                graph.addEdge(edgeData.from, edgeData.to, edgeData.weight);
            }

            PrimMST prim = new PrimMST();
            KruskalMST kruskal = new KruskalMST();

            PrimMST.MSTResult primResult = prim.findMST(graph);
            KruskalMST.MSTResult kruskalResult = kruskal.findMST(graph);

            SimpleJSONProcessor.ResultData result = new SimpleJSONProcessor.ResultData();
            result.graphId = graphData.id;
            result.vertices = graph.getVertexCount();
            result.edges = graph.getEdgeCount();

            result.prim = convertToAlgorithmResult(primResult);
            result.kruskal = convertToAlgorithmResult(kruskalResult);

            results.add(result);

            System.out.println("  Prim: cost=" + primResult.getTotalCost() +
                    ", time=" + primResult.getExecutionTime() + "ms");
            System.out.println("  Kruskal: cost=" + kruskalResult.getTotalCost() +
                    ", time=" + kruskalResult.getExecutionTime() + "ms");
        }

        SimpleJSONProcessor.writeOutputFile("src/Asik3_daa/data/output.json", results);
        System.out.println("\nResults written to data/output.json");
    }

    private static SimpleJSONProcessor.AlgorithmResult convertToAlgorithmResult(PrimMST.MSTResult result) {
        SimpleJSONProcessor.AlgorithmResult algoResult = new SimpleJSONProcessor.AlgorithmResult();
        algoResult.mstEdges = new ArrayList<>();
        for (Edge edge : result.getMstEdges()) {
            SimpleJSONProcessor.OutputEdge outputEdge = new SimpleJSONProcessor.OutputEdge();
            outputEdge.from = edge.getFrom();
            outputEdge.to = edge.getTo();
            outputEdge.weight = edge.getWeight();
            algoResult.mstEdges.add(outputEdge);
        }
        algoResult.totalCost = result.getTotalCost();
        algoResult.operationsCount = result.getOperationsCount();
        algoResult.executionTimeMs = result.getExecutionTime();
        return algoResult;
    }

    private static SimpleJSONProcessor.AlgorithmResult convertToAlgorithmResult(KruskalMST.MSTResult result) {
        SimpleJSONProcessor.AlgorithmResult algoResult = new SimpleJSONProcessor.AlgorithmResult();
        algoResult.mstEdges = new ArrayList<>();
        for (Edge edge : result.getMstEdges()) {
            SimpleJSONProcessor.OutputEdge outputEdge = new SimpleJSONProcessor.OutputEdge();
            outputEdge.from = edge.getFrom();
            outputEdge.to = edge.getTo();
            outputEdge.weight = edge.getWeight();
            algoResult.mstEdges.add(outputEdge);
        }
        algoResult.totalCost = result.getTotalCost();
        algoResult.operationsCount = result.getOperationsCount();
        algoResult.executionTimeMs = result.getExecutionTime();
        return algoResult;
    }
}