import java.util.*;

public class TopologicalSortDFS {
    static void dfs(int node, boolean[] visited, Stack<Integer> stack, List<List<Integer>> graph) {
        visited[node] = true;
        for (int neighbor : graph.get(node)) {
            if (!visited[neighbor]) {
                dfs(neighbor, visited, stack, graph);
            }
        }
        stack.push(node);
    }
    
    static void topologicalSort(int vertices, List<int[]> edges) {
        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < vertices; i++) {
            graph.add(new ArrayList<>());
        }
        for (int[] edge : edges) {
            graph.get(edge[0]).add(edge[1]);
        }
        
        boolean[] visited = new boolean[vertices];
        Stack<Integer> stack = new Stack<>();
        
        for (int i = 0; i < vertices; i++) {
            if (!visited[i]) {
                dfs(i, visited, stack, graph);
            }
        }
        
        System.out.print("Topological Order: ");
        while (!stack.isEmpty()) {
            System.out.print(stack.pop() + " ");
        }
    }
    
    public static void main(String[] args) {
        int vertices = 6;
        List<int[]> edges = Arrays.asList(
            new int[]{0, 2},
            new int[]{1, 2},
            new int[]{1, 3},
            new int[]{2, 4},
            new int[]{3, 5},
            new int[]{4, 5}
        );
        
        topologicalSort(vertices, edges);
    }
}

