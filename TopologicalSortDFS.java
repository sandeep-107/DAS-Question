import java.util.*;

public class TopologicalSortDFS {

    // Function to perform Topological Sort using DFS
    public static void topologicalSort(int vertices, List<List<Integer>> adj) {
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();

        // Call DFS for every unvisited node
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, visited, stack, adj);
            }
        }

        // Print contents of stack (this gives topological order)
        System.out.println("Topological Sort:");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }

    // DFS function
    private static void dfs(int node, boolean[] visited, Stack<Integer> stack, List<List<Integer>> adj) {
        visited[node] = true;

        // Visit all neighbors
        for (int neighbor : adj.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, stack, adj);
            }
        }

        // Push current node to stack after visiting neighbors
        stack.push(node);
    }

    // Main method
    public static void main(String[] args) {
        int vertices = 6; // Number of vertices
        List<List<Integer>> adj = new ArrayList<>();

        // Create adjacency list
        for (int i = 0; i < vertices; i++) {
            adj.add(new ArrayList<>());
        }

        // Add edges (u -> v)
        adj.get(5).add(2);
        adj.get(5).add(0);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(2).add(3);
        adj.get(3).add(1);

        // Perform Topological Sort
        topologicalSort(vertices, adj);
    }
}
