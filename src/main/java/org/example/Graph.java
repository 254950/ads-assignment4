import java.util.*;

public class Graph {

    private Map<Integer, List<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    public void addVertex(Vertex v) {
        adjacencyList.putIfAbsent(v.getId(), new ArrayList<>());
    }

    public void addEdge(Vertex from, Vertex to, int weight) {

        adjacencyList.get(from.getId())
                .add(new Edge(from, to, weight));

        adjacencyList.get(to.getId())
                .add(new Edge(to, from, weight));
    }

    public void printGraph() {

        for (int vertex : adjacencyList.keySet()) {

            System.out.print(vertex + " -> ");

            for (Edge edge : adjacencyList.get(vertex)) {
                System.out.print(
                        edge.getDestination().getId()
                                + "("
                                + edge.getWeight()
                                + ") "
                );
            }

            System.out.println();
        }
    }

    public void bfs(int start) {

        Set<Integer> visited = new HashSet<>();
        Queue<Integer> queue = new LinkedList<>();

        visited.add(start);
        queue.add(start);

        System.out.print("BFS: ");

        while (!queue.isEmpty()) {

            int current = queue.poll();
            System.out.print(current + " ");

            for (Edge edge : adjacencyList.get(current)) {

                int neighbor = edge.getDestination().getId();

                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }

        System.out.println();
    }

    public void dfs(int start) {

        Set<Integer> visited = new HashSet<>();

        System.out.print("DFS: ");
        dfsHelper(start, visited);
        System.out.println();
    }

    private void dfsHelper(int vertex, Set<Integer> visited) {

        visited.add(vertex);
        System.out.print(vertex + " ");

        for (Edge edge : adjacencyList.get(vertex)) {

            int neighbor = edge.getDestination().getId();

            if (!visited.contains(neighbor)) {
                dfsHelper(neighbor, visited);
            }
        }
    }

    public void dijkstra(int start) {

        Map<Integer, Integer> dist = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        for (int v : adjacencyList.keySet()) {
            dist.put(v, Integer.MAX_VALUE);
        }

        dist.put(start, 0);

        while (visited.size() < adjacencyList.size()) {

            int current = -1;
            int min = Integer.MAX_VALUE;

            for (int v : dist.keySet()) {
                if (!visited.contains(v) && dist.get(v) < min) {
                    min = dist.get(v);
                    current = v;
                }
            }

            if (current == -1) break;

            visited.add(current);

            for (Edge edge : adjacencyList.get(current)) {

                int neighbor = edge.getDestination().getId();
                int weight = edge.getWeight();

                if (!visited.contains(neighbor)
                        && dist.get(current) + weight < dist.get(neighbor)) {

                    dist.put(
                            neighbor,
                            dist.get(current) + weight
                    );
                }
            }
        }

        System.out.println("Shortest distances from vertex " + start);

        for (int v : dist.keySet()) {
            System.out.println(start + " -> " + v + " = " + dist.get(v));
        }
    }
}