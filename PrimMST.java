package Asik3_daa;

import java.util.*;

public class PrimMST {
    private int operationsCount;
    private long executionTime;

    public PrimMST() {
        this.operationsCount = 0;
        this.executionTime = 0;
    }

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        operationsCount = 0;

        if (graph.getVertexCount() == 0) {
            long endTime = System.nanoTime();
            executionTime = (endTime - startTime) / 1000000;
            return new MSTResult(new ArrayList<>(), 0, operationsCount, executionTime);
        }

        List<Edge> mstEdges = new ArrayList<>();
        Set<String> visited = new HashSet<>();
        PriorityQueue<Edge> pq = new PriorityQueue<>();
        int totalCost = 0;

        String startVertex = graph.getVertices().get(0);
        visited.add(startVertex);
        operationsCount++;

        List<Edge> startEdges = graph.getAdjacentEdges(startVertex);
        pq.addAll(startEdges);
        operationsCount += startEdges.size();

        while (!pq.isEmpty() && visited.size() < graph.getVertexCount()) {
            Edge edge = pq.poll();
            operationsCount++;

            String nextVertex = null;
            if (!visited.contains(edge.getFrom())) {
                nextVertex = edge.getFrom();
            } else if (!visited.contains(edge.getTo())) {
                nextVertex = edge.getTo();
            }

            if (nextVertex != null) {
                visited.add(nextVertex);
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                operationsCount += 3;

                for (Edge adjacentEdge : graph.getAdjacentEdges(nextVertex)) {
                    operationsCount++;
                    if (!visited.contains(adjacentEdge.getOtherVertex(nextVertex))) {
                        pq.add(adjacentEdge);
                        operationsCount++;
                    }
                }
            }
        }

        long endTime = System.nanoTime();
        executionTime = (endTime - startTime) / 1000000;

        return new MSTResult(mstEdges, totalCost, operationsCount, executionTime);
    }

    public static class MSTResult {
        private List<Edge> mstEdges;
        private int totalCost;
        private int operationsCount;
        private long executionTime;

        public MSTResult(List<Edge> mstEdges, int totalCost, int operationsCount, long executionTime) {
            this.mstEdges = mstEdges;
            this.totalCost = totalCost;
            this.operationsCount = operationsCount;
            this.executionTime = executionTime;
        }

        public List<Edge> getMstEdges() { return mstEdges; }
        public int getTotalCost() { return totalCost; }
        public int getOperationsCount() { return operationsCount; }
        public long getExecutionTime() { return executionTime; }
    }
}