public class Experiment {

    public void runTraversals(Graph g) {
        long startBFS = System.nanoTime();
        g.bfs(0);
        long endBFS = System.nanoTime();
        long bfsTime = endBFS - startBFS;
        long startDFS = System.nanoTime();
        g.dfs(0);
        long endDFS = System.nanoTime();
        long dfsTime = endDFS - startDFS;
        System.out.println("BFS Time: " + bfsTime + " ns");
        System.out.println("DFS Time: " + dfsTime + " ns");
    }

    public void runMultipleTests() {
        int[] sizes = {10, 30, 100};
        for (int size : sizes) {
            Graph g = new Graph();
            for (int i = 0; i < size; i++) {
                g.addVertex(new Vertex(i));
            }
            for (int i = 0; i < size - 1; i++) {
                g.addEdge(i, i + 1);
            }
            System.out.println("\nGraph with " + size + " vertices");
            runTraversals(g);
        }
    }
    public void printResults() {
        System.out.println("Experiments completed.");
    }
}