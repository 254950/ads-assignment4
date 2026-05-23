# Graph Traversal and Representation System

## Project Overview

This project implements a graph representation system using an adjacency list in Java.

The project includes:
- Vertex and Edge classes
- Graph implementation
- Breadth-First Search (BFS)
- Depth-First Search (DFS)
- Performance experiments on different graph sizes

---

## Graph Structure

A graph consists of:
- Vertices (nodes)
- Edges (connections between vertices)

The graph is represented using an adjacency list.

Example:

0 -> 1 2
1 -> 0 3
2 -> 0 4

---

## Classes

### Vertex.java
Represents a graph vertex with a unique ID.

### Edge.java
Represents a connection between two vertices.

### Graph.java
Stores the adjacency list and implements:
- addVertex()
- addEdge()
- printGraph()
- bfs()
- dfs()

### Experiment.java
Runs traversal experiments and measures execution time.

### Main.java
Creates graphs and runs BFS and DFS.

---

## BFS Algorithm

Breadth-First Search explores the graph level by level.

Data structure used:
- Queue

Steps:
1. Start from a vertex
2. Visit neighbors
3. Add neighbors to queue
4. Continue until all vertices are visited

Time Complexity:
O(V + E)

---

## DFS Algorithm

Depth-First Search explores as deep as possible before backtracking.

Data structure used:
- Stack / Recursion

Steps:
1. Start from a vertex
2. Visit one neighbor deeply
3. Backtrack when needed

Time Complexity:
O(V + E)

---

## Experimental Results

| Graph Size | BFS Time | DFS Time |
|---|---|---|
| 10 vertices | 208200 ns | 152700 ns |
| 30 vertices | 485500 ns | 407900 ns |
| 100 vertices | 1667400 ns | 1504100 ns |

---

## Analysis

### How does graph size affect BFS and DFS?

As the graph size increases, execution time also increases because more vertices and edges must be visited.

### Which traversal was faster?

DFS was slightly faster in these experiments.

### Do results match O(V + E)?

Yes. Both algorithms visit each vertex and edge once.

### When is BFS preferred over DFS?

BFS is preferred when searching for the shortest path.

### What are the limitations of DFS?

DFS may use deep recursion and consume more stack memory.

---

## Reflection

This project helped me understand graph traversal algorithms and adjacency list representation.

I learned the differences between BFS and DFS and how traversal order changes depending on the algorithm.

One challenge was implementing DFS recursion and managing visited vertices correctly.

---

## Screenshots

![img.png](docs/screenshots/img.png)
![img_2.png](docs/screenshots/img_2.png)
![img_1.png](docs/screenshots/img_1.png)
![img_3.png](docs/screenshots/img_3.png)
![img.png](img.png)

## Graph Diagram

The diagram below shows the structure of the graph used for BFS and DFS traversal.
![img_4.png](img_4.png)


## Bonus Task – Dijkstra's Algorithm

This bonus task extends the graph implementation by adding weighted edges and implementing Dijkstra’s shortest path algorithm.

Changes made:
- Added weight field to Edge class
- Updated graph structure to support weighted edges
- Implemented dijkstra(int start) method
- Calculated shortest distance from a starting vertex to all other vertices

The algorithm uses adjacency lists, visited nodes, and distance calculations to determine the shortest path.