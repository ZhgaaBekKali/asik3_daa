package Asik3_daa;

import java.util.*;

public class SimpleTestRunner {

    public static void runAllTests() {
        System.out.println("=== Running MST Algorithm Tests ===\n");

        testSmallGraphCorrectness();
        testAcyclicMST();
        testDisconnectedGraph();
        testPerformanceComparison();

        System.out.println("\n=== All Tests Completed ===");
    }

    public static void testSmallGraphCorrectness() {
        System.out.println("Test 1: Small Graph Correctness");

        List<String> vertices = Arrays.asList("A", "B", "C", "D");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 1),
                new Edge("A", "C", 4),
                new Edge("B", "C", 2),
                new Edge("C", "D", 3),
                new Edge("B", "D", 5)
        );

        Graph graph = new Graph(vertices, edges);
        PrimMST prim = new PrimMST();
        KruskalMST kruskal = new KruskalMST();

        PrimMST.MSTResult primResult = prim.findMST(graph);
        KruskalMST.MSTResult kruskalResult = kruskal.findMST(graph);

        boolean sameCost = primResult.getTotalCost() == kruskalResult.getTotalCost();
        boolean primEdgesCorrect = primResult.getMstEdges().size() == vertices.size() - 1;
        boolean kruskalEdgesCorrect = kruskalResult.getMstEdges().size() == vertices.size() - 1;
        boolean primTimeValid = primResult.getExecutionTime() >= 0;
        boolean kruskalTimeValid = kruskalResult.getExecutionTime() >= 0;
        boolean primOpsValid = primResult.getOperationsCount() >= 0;
        boolean kruskalOpsValid = kruskalResult.getOperationsCount() >= 0;

        printTestResult("Same cost for both algorithms", sameCost);
        printTestResult("Prim MST has V-1 edges", primEdgesCorrect);
        printTestResult("Kruskal MST has V-1 edges", kruskalEdgesCorrect);
        printTestResult("Prim execution time valid", primTimeValid);
        printTestResult("Kruskal execution time valid", kruskalTimeValid);
        printTestResult("Prim operations count valid", primOpsValid);
        printTestResult("Kruskal operations count valid", kruskalOpsValid);

        System.out.println("Prim Cost: " + primResult.getTotalCost() +
                ", Kruskal Cost: " + kruskalResult.getTotalCost());
        System.out.println();
    }

    public static void testAcyclicMST() {
        System.out.println("Test 2: Acyclic MST Verification");

        List<String> vertices = Arrays.asList("A", "B", "C", "D", "E");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 4),
                new Edge("A", "C", 3),
                new Edge("B", "C", 2),
                new Edge("B", "D", 5),
                new Edge("C", "D", 7),
                new Edge("C", "E", 8),
                new Edge("D", "E", 6)
        );

        Graph graph = new Graph(vertices, edges);
        PrimMST prim = new PrimMST();
        PrimMST.MSTResult result = prim.findMST(graph);

        boolean edgesCorrect = result.getMstEdges().size() == vertices.size() - 1;
        boolean costValid = result.getTotalCost() > 0;

        printTestResult("MST has exactly V-1 edges", edgesCorrect);
        printTestResult("MST cost is positive", costValid);

        System.out.println("MST Cost: " + result.getTotalCost() +
                ", Edges: " + result.getMstEdges().size() +
                " (expected: " + (vertices.size() - 1) + ")");
        System.out.println();
    }

    public static void testDisconnectedGraph() {
        System.out.println("Test 3: Disconnected Graph Handling");

        List<String> vertices = Arrays.asList("A", "B", "C", "D");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 1),
                new Edge("C", "D", 2)
        );

        Graph graph = new Graph(vertices, edges);
        PrimMST prim = new PrimMST();
        PrimMST.MSTResult result = prim.findMST(graph);

        boolean edgesLessThanExpected = result.getMstEdges().size() < vertices.size() - 1;

        printTestResult("MST has fewer than V-1 edges for disconnected graph", edgesLessThanExpected);

        System.out.println("MST Edges: " + result.getMstEdges().size() +
                " (expected less than: " + (vertices.size() - 1) + ")");
        System.out.println();
    }

    public static void testPerformanceComparison() {
        System.out.println("Test 4: Performance Comparison");

        List<String> vertices = Arrays.asList("A", "B", "C", "D", "E", "F");
        List<Edge> edges = Arrays.asList(
                new Edge("A", "B", 4), new Edge("A", "C", 2), new Edge("B", "C", 1),
                new Edge("B", "D", 5), new Edge("C", "D", 8), new Edge("C", "E", 10),
                new Edge("D", "E", 2), new Edge("D", "F", 6), new Edge("E", "F", 3)
        );

        Graph graph = new Graph(vertices, edges);
        PrimMST prim = new PrimMST();
        KruskalMST kruskal = new KruskalMST();

        PrimMST.MSTResult primResult = prim.findMST(graph);
        KruskalMST.MSTResult kruskalResult = kruskal.findMST(graph);

        boolean sameCost = primResult.getTotalCost() == kruskalResult.getTotalCost();

        printTestResult("Algorithms produce same MST cost", sameCost);

        System.out.println("Prim - Time: " + primResult.getExecutionTime() +
                "ms, Operations: " + primResult.getOperationsCount());
        System.out.println("Kruskal - Time: " + kruskalResult.getExecutionTime() +
                "ms, Operations: " + kruskalResult.getOperationsCount());
        System.out.println("MST Cost: " + primResult.getTotalCost());
        System.out.println();
    }

    private static void printTestResult(String testName, boolean passed) {
        String status = passed ? "PASS" : "FAIL";
        String symbol = passed ? "✓" : "✗";
        System.out.println("  " + symbol + " " + testName + ": " + status);
    }

    public static void main(String[] args) {
        runAllTests();
    }
}