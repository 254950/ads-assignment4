public class Experiment {

    public void runTraversals(Graph g) {

        System.out.println("BFS:");
        g.bfs(0);

        System.out.println("DFS:");
        g.dfs(0);

        System.out.println("Dijkstra:");
        g.dijkstra(0);
    }

    public void runMultipleTests() {

        for (int size = 5; size <= 10; size++) {

            Graph g = new Graph();

            for (int i = 0; i < size; i++) {
                g.addVertex(new Vertex(i));
            }

            for (int i = 0; i < size - 1; i++) {
                g.addEdge(
                        new Vertex(i),
                        new Vertex(i + 1),
                        1
                );
            }

            System.out.println("\nGraph with " + size + " vertices");
            runTraversals(g);
        }
    }
    public void printResults() {
        System.out.println("Experiments completed.");
    }
}