package Asik3_daa;

import java.util.*;

public class KruskalMST {
    private int operationsCount;
    private long executionTime;

    public KruskalMST() {
        this.operationsCount = 0;
        this.executionTime = 0;
    }

    public MSTResult findMST(Graph graph) {
        long startTime = System.nanoTime();
        operationsCount = 0;

        List<Edge> mstEdges = new ArrayList<>();
        int totalCost = 0;

        List<Edge> allEdges = new ArrayList<>(graph.getEdges());
        Collections.sort(allEdges);
        operationsCount += allEdges.size() * (int)(Math.log(allEdges.size()) + 1);

        UnionFind uf = new UnionFind(graph.getVertices());
        operationsCount += graph.getVertexCount();

        for (Edge edge : allEdges) {
            operationsCount++;
            if (mstEdges.size() == graph.getVertexCount() - 1) {
                break;
            }

            String fromRoot = uf.find(edge.getFrom());
            String toRoot = uf.find(edge.getTo());
            operationsCount += 2;

            if (!fromRoot.equals(toRoot)) {
                mstEdges.add(edge);
                totalCost += edge.getWeight();
                uf.union(edge.getFrom(), edge.getTo());
                operationsCount += 3;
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

    private static class UnionFind {
        private Map<String, String> parent;
        private Map<String, Integer> rank;

        public UnionFind(List<String> vertices) {
            parent = new HashMap<>();
            rank = new HashMap<>();
            for (String vertex : vertices) {
                parent.put(vertex, vertex);
                rank.put(vertex, 0);
            }
        }

        public String find(String vertex) {
            if (!parent.get(vertex).equals(vertex)) {
                parent.put(vertex, find(parent.get(vertex)));
            }
            return parent.get(vertex);
        }

        public void union(String vertex1, String vertex2) {
            String root1 = find(vertex1);
            String root2 = find(vertex2);

            if (!root1.equals(root2)) {
                if (rank.get(root1) < rank.get(root2)) {
                    parent.put(root1, root2);
                } else if (rank.get(root1) > rank.get(root2)) {
                    parent.put(root2, root1);
                } else {
                    parent.put(root2, root1);
                    rank.put(root1, rank.get(root1) + 1);
                }
            }
        }
    }
}