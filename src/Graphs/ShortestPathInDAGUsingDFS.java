package Graphs;

import java.util.*;

public class ShortestPathInDAGUsingDFS
{

    static class Pair {
        int node;
        int weight;

        Pair(int node, int weight) {
            this.node = node;
            this.weight = weight;
        }
    }

    static class Solution {

        public ArrayList<Integer> shortestPath(int V, int[][] edges) {

            // Step 1: Create adjacency list
            ArrayList<ArrayList<Pair>> adj = new ArrayList<>();

            for (int i = 0; i < V; i++) {
                adj.add(new ArrayList<>());
            }

            for (int[] edge : edges) {

                int u = edge[0];
                int v = edge[1];
                int wt = edge[2];

                adj.get(u).add(new Pair(v, wt));
            }

            // Step 2: Find topological ordering
            boolean[] visited = new boolean[V];

            Stack<Integer> stack = new Stack<>();

            for (int i = 0; i < V; i++) {

                if (!visited[i]) {
                    topoSort(i, adj, visited, stack);
                }
            }

            // Step 3: Initialize distances
            int[] dist = new int[V];

            Arrays.fill(dist, Integer.MAX_VALUE);

            // Source vertex
            dist[0] = 0;

            // Step 4: Process vertices in topological order
            while (!stack.isEmpty()) {

                int node = stack.pop();

                // Ignore unreachable vertices
                if (dist[node] == Integer.MAX_VALUE) {
                    continue;
                }

                // Relax all outgoing edges
                for (Pair neighbor : adj.get(node)) {

                    int v = neighbor.node;
                    int wt = neighbor.weight;

                    if (dist[node] + wt < dist[v]) {

                        dist[v] = dist[node] + wt;
                    }
                }
            }

            // Step 5: Convert unreachable distances to -1
            ArrayList<Integer> result = new ArrayList<>();

            for (int i = 0; i < V; i++) {

                if (dist[i] == Integer.MAX_VALUE) {
                    result.add(-1);
                } else {
                    result.add(dist[i]);
                }
            }

            return result;
        }

        // DFS-based Topological Sort
        private void topoSort(
                int node,
                ArrayList<ArrayList<Pair>> adj,
                boolean[] visited,
                Stack<Integer> stack) {

            visited[node] = true;

            for (Pair neighbor : adj.get(node)) {

                int v = neighbor.node;

                if (!visited[v]) {
                    topoSort(v, adj, visited, stack);
                }
            }

            // Push after visiting all neighbors
            stack.push(node);
        }
    }

    public static void main(String[] args) {

        Solution sol = new Solution();

        int V = 6;

        int[][] edges = {
                {0, 1, 2},
                {0, 4, 1},
                {4, 5, 4},
                {4, 2, 2},
                {1, 2, 3},
                {2, 3, 6},
                {5, 3, 1}
        };

        ArrayList<Integer> ans = sol.shortestPath(V, edges);

        System.out.println(ans);
    }
}
