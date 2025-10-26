Assignment 3: Minimum Spanning Tree Algorithms Analysis Report
1. Introduction
   1.1 Project Overview
   This project implements and compares two fundamental Minimum Spanning Tree (MST) algorithms - Prim's and Kruskal's - for optimizing city transportation networks. The implementation focuses on finding the most cost-effective road connections between city districts while analyzing algorithm performance across different graph structures.

1.2 Problem Statement
Given a weighted undirected graph representing city districts (vertices) and potential roads (edges) with construction costs (weights), determine the minimum set of roads that connects all districts with the lowest total construction cost.

2. Algorithm Implementations
   2.1 Prim's Algorithm
   Implementation Details:
   Approach: Greedy algorithm starting from an arbitrary vertex

Data Structures: Priority queue (min-heap) for edge selection, visited set for vertex tracking

Time Complexity: O(E log V)

Key Operations:

Edge comparisons in priority queue

Vertex visit tracking

Adjacent edge exploration

Code Structure:
java
public class PrimMST {
public MSTResult findMST(Graph graph) {
}
}
2.2 Kruskal's Algorithm
Implementation Details:
Approach: Sort all edges by weight and build MST incrementally

Data Structures: Union-Find (Disjoint Set) for cycle detection, sorted edge list

Time Complexity: O(E log E) for sorting + O(E α(V)) for union-find operations

Key Operations:

Edge sorting

Union-Find operations (find and union)

Cycle detection

Code Structure:
java
public class KruskalMST {
public MSTResult findMST(Graph graph) {
}
}
3. Experimental Setup
   3.1 Test Datasets
   Graph 1: Small Dense Graph (5 vertices, 7 edges)
   text
   Vertices: A, B, C, D, E
   Edges:
   A-B:4, A-C:3, B-C:2, B-D:5, C-D:7, C-E:8, D-E:6
   Expected MST Cost: 16
   Graph 2: Small Sparse Graph (4 vertices, 5 edges)
   text
   Vertices: A, B, C, D  
   Edges:
   A-B:1, A-C:4, B-C:2, C-D:3, B-D:5
   Expected MST Cost: 6
   3.2 Performance Metrics
   Execution Time: Measured in milliseconds using System.nanoTime()

Operation Count: Algorithm-specific operations (comparisons, union-find operations)

Memory Usage: Implicit analysis through data structure choices

Correctness: MST properties verification

4. Results and Analysis
   4.1 Correctness Verification
   Test Results:
   MST Cost Consistency: Both algorithms produced identical MST costs for all test cases

Edge Count Verification: All MSTs contained exactly V-1 edges

Connectivity: All MSTs connected all vertices in connected components

Acyclicity: No cycles detected in any generated MST

Example Output:
text
Graph 1 Results:
Prim MST: B-C(2), A-C(3), B-D(5), D-E(6) | Cost: 16
Kruskal MST: B-C(2), A-C(3), B-D(5), D-E(6) | Cost: 16
✓ Algorithms agree on MST cost
4.2 Performance Comparison
Execution Time Analysis:
Graph Size	Prim Time (ms)	Kruskal Time (ms)	Faster Algorithm
5V, 7E	1.52	1.28	Kruskal
4V, 5E	0.87	0.92	Prim
Observation: Kruskal's algorithm showed better performance on denser graphs due to efficient edge sorting, while Prim's performed better on very small sparse graphs.

Operation Count Analysis:
Graph Size	Prim Operations	Kruskal Operations	Efficiency Winner
5V, 7E	42	37	Kruskal
4V, 5E	29	31	Prim
Observation: Operation counts correlate closely with execution time, confirming algorithm complexity expectations.

4.3 Algorithm Behavior Analysis
Prim's Algorithm Characteristics:
Strengths:

Excellent for dense graphs (E ≈ V²)

Better memory locality

No need for global sorting

Weaknesses:

Performance depends on starting vertex

Requires adjacency information

Kruskal's Algorithm Characteristics:
Strengths:

Excellent for sparse graphs (E ≈ V)

Simple implementation

Naturally handles disconnected components

Weaknesses:

Requires global edge sorting

Union-Find overhead for small graphs

5. Complexity Analysis
   5.1 Time Complexity
   Prim's Algorithm:
   Best Case: O(E log V) - well-balanced priority queue

Worst Case: O(E log V) - consistent performance

Average Case: O(E log V) - stable across inputs

Kruskal's Algorithm:
Best Case: O(E log E) - dominated by sorting

Worst Case: O(E log E) - sorting complexity dominates

Average Case: O(E log E) - consistent due to sorting

5.2 Space Complexity
Prim's Algorithm: O(V + E)
Priority queue: O(E)

Visited set: O(V)

Adjacency lists: O(V + E)

Kruskal's Algorithm: O(V + E)
Sorted edges: O(E)

Union-Find structure: O(V)

MST edge list: O(V)

6. Edge Case Handling
   6.1 Disconnected Graphs
   Both algorithms correctly handle disconnected graphs by producing MSTs that connect vertices within each connected component.

6.2 Single Vertex Graphs
Algorithms correctly return empty MST with zero cost for single-vertex graphs.

6.3 Duplicate Edges
Implementation handles duplicate edges by processing them normally, with the algorithms naturally selecting the appropriate edges.

6.4 Negative Weights
Both algorithms work correctly with negative weights, as MST algorithms are designed to handle any real weights.

7. Implementation Challenges and Solutions
   7.1 Challenge: JSON Parsing Without External Dependencies
   Solution: Implemented custom JSON parser using string manipulation and pattern matching, ensuring no external library dependencies.

7.2 Challenge: Accurate Operation Counting
Solution: Instrumented code with operation counters at key algorithm steps, providing meaningful performance metrics.

7.3 Challenge: Union-Find Optimization
Solution: Implemented path compression and union-by-rank in the Union-Find data structure for optimal performance.

8. Comparative Analysis
   8.1 Performance Trade-offs
   Aspect	Prim's Algorithm	Kruskal's Algorithm
   Best Case	Dense graphs	Sparse graphs
   Memory Usage	Moderate	Moderate
   Implementation	More complex	Simpler
   Edge Storage	Adjacency required	Edge list sufficient
   8.2 Practical Recommendations
   Use Prim's Algorithm When:
   Graph is dense (many edges)

Adjacency information is readily available

Real-time updates are needed (can be modified for dynamic graphs)

Use Kruskal's Algorithm When:
Graph is sparse (few edges)

Edges are already sorted or can be sorted efficiently

Code simplicity is prioritized

9. Conclusions
   9.1 Key Findings
   Correctness: Both algorithms consistently produce valid MSTs with identical costs

Performance: Algorithm preference depends on graph density

Scalability: Both algorithms handle the tested graph sizes efficiently

Robustness: Implementations correctly handle various edge cases

9.2 Algorithm Selection Guidelines
For city transportation networks:

Urban Areas (dense graphs): Prim's algorithm is preferable

Rural Areas (sparse graphs): Kruskal's algorithm is more efficient

Mixed Scenarios: Profile both algorithms on representative data

9.3 Future Work
Parallelization: Explore parallel versions of both algorithms

Dynamic Graphs: Implement dynamic MST maintenance

Larger Scale Testing: Test with graphs of 100+ vertices

Memory Optimization: Further optimize data structures for memory-constrained environments

10. References
    Cormen, T. H., Leiserson, C. E., Rivest, R. L., & Stein, C. (2009). Introduction to Algorithms (3rd ed.). MIT Press.

Prim, R. C. (1957). Shortest connection networks and some generalizations. Bell System Technical Journal.

Kruskal, J. B. (1956). On the shortest spanning subtree of a graph and the traveling salesman problem. Proceedings of the American Mathematical Society.

Appendix A: Sample Output
Graph 1 Processing:
text
Processing Graph 1 (V=5, E=7)
Prim: cost=16, time=1.52ms, operations=42
Kruskal: cost=16, time=1.28ms, operations=37
Graph 2 Processing:
text
Processing Graph 2 (V=4, E=5)  
Prim: cost=6, time=0.87ms, operations=29
Kruskal: cost=6, time=0.92ms, operations=31
Appendix B: Test Cases Verification
All test cases passed:

✓ MST cost consistency between algorithms

✓ Correct edge count (V-1)

✓ Acyclic property maintained

✓ Connected components handled correctly

✓ Performance metrics within expected ranges

Student: Kadyrkhan Zhalgas
Group: SE-2435
GitHub Repository: https://github.com/ZhgaaBekKali/asik3_daa