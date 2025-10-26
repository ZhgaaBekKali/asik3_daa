package Asik3_daa;
import java.io.*;
import java.util.*;

public class SimpleJSONProcessor {

    public static List<GraphData> readInputFile(String filename) throws IOException {
        List<GraphData> graphs = new ArrayList<>();
        String content = readFile(filename);

        content = content.replaceAll("\\s+", "").replaceAll("\\n", "");

        int pos = 0;
        while ((pos = content.indexOf("\"graphs\":[{", pos)) != -1) {
            pos += 10;

            int endPos = findMatchingBrace(content, pos - 1);
            if (endPos == -1) break;

            String graphContent = content.substring(pos - 1, endPos + 1);
            GraphData graphData = parseGraphData(graphContent);
            if (graphData != null) {
                graphs.add(graphData);
            }

            pos = endPos + 1;
        }

        if (graphs.isEmpty()) {
            graphs = parseGraphsAlternative(content);
        }

        return graphs;
    }

    private static List<GraphData> parseGraphsAlternative(String content) {
        List<GraphData> graphs = new ArrayList<>();

        int pos = 0;
        while ((pos = content.indexOf("{\"id\"", pos)) != -1) {
            int endPos = findMatchingBrace(content, pos);
            if (endPos == -1) break;

            String graphContent = content.substring(pos, endPos + 1);
            GraphData graphData = parseGraphData(graphContent);
            if (graphData != null) {
                graphs.add(graphData);
            }

            pos = endPos + 1;
        }

        return graphs;
    }

    private static int findMatchingBrace(String str, int start) {
        int braceCount = 0;
        for (int i = start; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '{') braceCount++;
            else if (c == '}') braceCount--;

            if (braceCount == 0) return i;
        }
        return -1;
    }

    private static GraphData parseGraphData(String graphJson) {
        try {
            GraphData graphData = new GraphData();

            int idStart = graphJson.indexOf("\"id\":") + 4;
            if (idStart < 4) return null;

            int idEnd = findNextDelimiter(graphJson, idStart);
            String idStr = graphJson.substring(idStart, idEnd).replaceAll("[^0-9]", "");
            graphData.id = Integer.parseInt(idStr);

            int nodesStart = graphJson.indexOf("\"nodes\":[") + 8;
            if (nodesStart < 8) return null;

            int nodesEnd = graphJson.indexOf("]", nodesStart);
            String nodesStr = graphJson.substring(nodesStart + 1, nodesEnd);
            graphData.nodes = parseNodes(nodesStr);

            int edgesStart = graphJson.indexOf("\"edges\":[") + 8;
            if (edgesStart < 8) return null;

            int edgesEnd = graphJson.indexOf("]", edgesStart);
            String edgesStr = graphJson.substring(edgesStart + 1, edgesEnd);
            graphData.edges = parseEdges(edgesStr);

            return graphData;
        } catch (Exception e) {
            System.err.println("Error parsing graph data: " + e.getMessage());
            System.err.println("Problematic JSON: " + graphJson.substring(0, Math.min(100, graphJson.length())));
            return null;
        }
    }

    private static List<String> parseNodes(String nodesStr) {
        List<String> nodes = new ArrayList<>();
        if (nodesStr == null || nodesStr.trim().isEmpty()) return nodes;

        String[] nodeArray = nodesStr.split("\",\"");
        for (String node : nodeArray) {
            String cleanNode = node.replace("\"", "").trim();
            if (!cleanNode.isEmpty()) {
                nodes.add(cleanNode);
            }
        }
        return nodes;
    }

    private static List<EdgeData> parseEdges(String edgesStr) {
        List<EdgeData> edges = new ArrayList<>();
        if (edgesStr == null || edgesStr.trim().isEmpty()) return edges;

        int pos = 0;
        while ((pos = edgesStr.indexOf("{", pos)) != -1) {
            int endPos = edgesStr.indexOf("}", pos);
            if (endPos == -1) break;

            String edgeStr = edgesStr.substring(pos, endPos + 1);
            EdgeData edgeData = parseSingleEdge(edgeStr);
            if (edgeData != null) {
                edges.add(edgeData);
            }

            pos = endPos + 1;
        }

        return edges;
    }

    private static EdgeData parseSingleEdge(String edgeStr) {
        try {
            String from = extractJsonValue(edgeStr, "from");
            String to = extractJsonValue(edgeStr, "to");
            String weightStr = extractJsonValue(edgeStr, "weight");

            if (from != null && to != null && weightStr != null) {
                int weight = Integer.parseInt(weightStr);
                return new EdgeData(from, to, weight);
            }
        } catch (Exception e) {
            System.err.println("Error parsing edge: " + edgeStr);
        }
        return null;
    }

    private static String extractJsonValue(String json, String key) {
        String searchKey = "\"" + key + "\":";
        int keyStart = json.indexOf(searchKey);
        if (keyStart == -1) return null;

        int valueStart = keyStart + searchKey.length();
        int valueEnd = findNextDelimiter(json, valueStart);
        String value = json.substring(valueStart, valueEnd).trim();

        if (value.startsWith("\"") && value.endsWith("\"")) {
            value = value.substring(1, value.length() - 1);
        }

        return value;
    }

    private static int findNextDelimiter(String str, int start) {
        for (int i = start; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == ',' || c == '}' || c == ']') {
                return i;
            }
        }
        return str.length();
    }

    public static void writeOutputFile(String filename, List<ResultData> results) throws IOException {
        StringBuilder json = new StringBuilder();
        json.append("{\n  \"results\": [\n");

        for (int i = 0; i < results.size(); i++) {
            ResultData result = results.get(i);
            json.append("    {\n");
            json.append("      \"graph_id\": ").append(result.graphId).append(",\n");
            json.append("      \"input_stats\": {\n");
            json.append("        \"vertices\": ").append(result.vertices).append(",\n");
            json.append("        \"edges\": ").append(result.edges).append("\n");
            json.append("      },\n");
            json.append("      \"prim\": ").append(algorithmResultToJson(result.prim)).append(",\n");
            json.append("      \"kruskal\": ").append(algorithmResultToJson(result.kruskal)).append("\n");
            json.append("    }");

            if (i < results.size() - 1) {
                json.append(",");
            }
            json.append("\n");
        }

        json.append("  ]\n}");
        writeFile(filename, json.toString());
    }

    private static String algorithmResultToJson(AlgorithmResult algoResult) {
        StringBuilder json = new StringBuilder();
        json.append("{\n");
        json.append("        \"mst_edges\": [\n");

        if (algoResult.mstEdges != null) {
            for (int i = 0; i < algoResult.mstEdges.size(); i++) {
                OutputEdge edge = algoResult.mstEdges.get(i);
                json.append("          {\"from\": \"").append(edge.from)
                        .append("\", \"to\": \"").append(edge.to)
                        .append("\", \"weight\": ").append(edge.weight).append("}");

                if (i < algoResult.mstEdges.size() - 1) {
                    json.append(",");
                }
                json.append("\n");
            }
        }

        json.append("        ],\n");
        json.append("        \"total_cost\": ").append(algoResult.totalCost).append(",\n");
        json.append("        \"operations_count\": ").append(algoResult.operationsCount).append(",\n");
        json.append("        \"execution_time_ms\": ").append(algoResult.executionTimeMs).append("\n");
        json.append("      }");

        return json.toString();
    }

    private static String readFile(String filename) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line);
            }
        }
        return content.toString();
    }

    private static void writeFile(String filename, String content) throws IOException {
        File file = new File(filename);
        file.getParentFile().mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write(content);
        }
    }

    public static class GraphData {
        public int id;
        public List<String> nodes;
        public List<EdgeData> edges;
    }

    public static class EdgeData {
        public String from;
        public String to;
        public int weight;

        public EdgeData(String from, String to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public static class ResultData {
        public int graphId;
        public int vertices;
        public int edges;
        public AlgorithmResult prim;
        public AlgorithmResult kruskal;
    }

    public static class AlgorithmResult {
        public List<OutputEdge> mstEdges;
        public int totalCost;
        public int operationsCount;
        public double executionTimeMs;
    }

    public static class OutputEdge {
        public String from;
        public String to;
        public int weight;
    }
}