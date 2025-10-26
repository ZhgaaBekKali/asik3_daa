Assignment 3: Optimization of a City Transportation Network (Minimum Spanning Tree)
Overview
This project implements Prim's and Kruskal's algorithms to find Minimum Spanning Trees (MST) for optimizing city transportation networks. The implementation determines the minimum set of roads that connect all city districts with the lowest possible total construction cost.

Objective
Apply graph theory concepts to solve real-world transportation optimization problems

Compare the efficiency and performance of Prim's vs Kruskal's algorithms

Analyze algorithm behavior on graphs of different sizes and densities

Project Structure
text
├── Asik3_daa/
│   ├── Graph.java              # Graph data structure implementation
│   ├── Edge.java               # Edge representation with weight
│   ├── PrimMST.java           # Prim's algorithm implementation
│   ├── KruskalMST.java        # Kruskal's algorithm implementation
│   ├── SimpleJSONProcessor.java # JSON file handling (no external dependencies)
│   ├── SimpleTestRunner.java   # Comprehensive test suite
│   └── Main.java              # Main application runner
├── data/
│   ├── input.json             # Input graphs data
│   └── output.json            # Algorithm results output
├── docs/
│   └── report.md              # Detailed analysis report
└── README.md                  # This file
Features
Dependency-Free: No external libraries required (pure Java)

Two MST Algorithms: Complete implementations of both Prim's and Kruskal's

Performance Metrics: Execution time, operation counts, and memory usage

Comprehensive Testing: Automated tests for correctness and performance

JSON I/O: Read input and write results in JSON format

Graph Analysis: Handle graphs of various sizes and densities

Implementation Details
Algorithms Implemented
Prim's Algorithm
Approach: Greedy algorithm that grows MST from an arbitrary starting vertex

Time Complexity: O(E log V) using priority queue

Best For: Dense graphs

Kruskal's Algorithm
Approach: Greedy algorithm that sorts all edges and builds MST incrementally

Time Complexity: O(E log E) for sorting + O(E α(V)) for union-find

Best For: Sparse graphs

Data Structures
Graph: Adjacency list representation

Edge: Weighted edge with comparable interface

Union-Find: For Kruskal's algorithm cycle detection

Input Format
JSON Input Structure
json
{
"graphs": [
{
"id": 1,
"nodes": ["A", "B", "C", "D", "E"],
"edges": [
{"from": "A", "to": "B", "weight": 4},
{"from": "A", "to": "C", "weight": 3},
{"from": "B", "to": "C", "weight": 2}
]
}
]
}
Output Format
JSON Output Structure
json
{
"results": [
{
"graph_id": 1,
"input_stats": {
"vertices": 5,
"edges": 7
},
"prim": {
"mst_edges": [
{"from": "B", "to": "C", "weight": 2}
],
"total_cost": 16,
"operations_count": 42,
"execution_time_ms": 1.52
},
"kruskal": {
"mst_edges": [
{"from": "B", "to": "C", "weight": 2}
],
"total_cost": 16,
"operations_count": 37,
"execution_time_ms": 1.28
}
}
]
}
Testing
Test Categories
Correctness Tests

MST total cost consistency between algorithms

MST contains exactly V-1 edges

MST is acyclic and connects all vertices

Handling of disconnected graphs

Performance Tests

Execution time measurements

Operation counts comparison

Scalability with graph size

Edge Cases

Single vertex graphs

Disconnected graphs

Complete graphs

Graphs with duplicate edges

Running Tests
bash
# Compile all files
javac *.java

# Run comprehensive test suite
java SimpleTestRunner

# Run main application
java Main
Assignment Requirements Checklist
Implemented Requirements
Read input data from JSON file

Implement Prim's algorithm

Implement Kruskal's algorithm

Determine MST edges and total cost

Count algorithm operations

Measure execution time

Handle graphs of different sizes

Write results to JSON file

Comprehensive testing suite

Performance comparison analysis

Bonus Features
Custom Graph data structure

Object-oriented design

No external dependencies

Error handling and validation

Modular and extensible code

Performance Analysis
Key Metrics Tracked
Execution Time: Real-time performance in milliseconds

Operation Count: Algorithm-specific operations (comparisons, unions, etc.)

Memory Usage: Space complexity analysis

Scalability: Performance with increasing graph sizes

Expected Results
Both algorithms should produce identical MST costs

Prim's typically faster on dense graphs

Kruskal's typically faster on sparse graphs

Operation counts provide insight into algorithmic efficiency

Learning Outcomes
Through this assignment, students will:

Understand MST algorithms and their applications

Compare algorithm performance empirically

Analyze time and space complexity

Implement efficient data structures

Develop testing strategies for algorithms

Interpret and present performance results

Report Contents
The analytical report includes:

Algorithm implementation details

Performance comparison results

Time and space complexity analysis

Conclusions and recommendations

Graph visualization examples

Usage Examples
Basic Usage
java
Graph graph = new Graph();
graph.addVertex("A");
graph.addVertex("B");
graph.addEdge("A", "B", 4);

PrimMST prim = new PrimMST();
PrimMST.MSTResult result = prim.findMST(graph);

KruskalMST kruskal = new KruskalMST();
KruskalMST.MSTResult result = kruskal.findMST(graph);
File Processing
java
List<Graph> graphs = SimpleJSONProcessor.readGraphsFromFile("data/input.json");
SimpleJSONProcessor.writeResultsToFile("data/output.json", results);
Technical Details
System Requirements
Java Version: 8 or higher

Memory: Sufficient for graph processing

Dependencies: None (pure Java implementation)

Compilation and Execution
bash
# Compile all source files
javac -d . src/*.java

# Run the application
java Main

# Run tests only
java SimpleTestRunner
References
Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2009). Introduction to Algorithms

Prim, R. C. (1957). Shortest connection networks and some generalizations

Kruskal, J. B. (1956). On the shortest spanning subtree of a graph

Author
Name: Kadyrkhan Zhalgas
Group: SE-2435

License
This project is for educational purposes as part of academic coursework.