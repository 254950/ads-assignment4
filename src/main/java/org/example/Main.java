public class Main {

    public static void main(String[] args) {

        Graph graph = new Graph();

        for (int i = 0; i < 5; i++) {
            graph.addVertex(new Vertex(i));
        }

        graph.addEdge(new Vertex(0), new Vertex(1), 4);
        graph.addEdge(new Vertex(0), new Vertex(2), 2);
        graph.addEdge(new Vertex(1), new Vertex(2), 5);
        graph.addEdge(new Vertex(1), new Vertex(3), 10);
        graph.addEdge(new Vertex(2), new Vertex(4), 3);
        graph.addEdge(new Vertex(4), new Vertex(3), 4);

        System.out.println("Graph:");
        graph.printGraph();

        graph.bfs(0);

        graph.dfs(0);

        graph.dijkstra(0);
    }
}