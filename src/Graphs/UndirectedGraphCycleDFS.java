
package Graphs;

import java.util.ArrayList;

public class UndirectedGraphCycleDFS {

    public static boolean cycleDFS(
            ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        int vis[] = new int[V];

        for (int i = 1; i < V; i++) {

            if (vis[i] == 0) {

                if (dfs(i, -1, vis, adj)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static boolean dfs(
            int node,
            int parent,
            int vis[],
            ArrayList<ArrayList<Integer>> adj) {

        vis[node] = 1;

        for (int adjNodes : adj.get(node)) {

            if (vis[adjNodes] == 0) {

                if (dfs(adjNodes, node, vis, adj)) {
                    return true;
                }

            }
            else if (adjNodes != parent) {

                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        // Graph 1: Contains a cycle
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        int V = 7;

        for (int i = 0; i <= V; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(1).add(2);
        adj.get(1).add(3);

        adj.get(2).add(1);
        adj.get(2).add(5);

        adj.get(3).add(1);
        adj.get(3).add(4);
        adj.get(3).add(6);

        adj.get(4).add(3);

        adj.get(5).add(2);
        adj.get(5).add(7);

        adj.get(6).add(3);
        adj.get(6).add(7);

        adj.get(7).add(5);
        adj.get(7).add(6);

        System.out.println(cycleDFS(adj));

        // Graph 2: Does not contain a cycle
        ArrayList<ArrayList<Integer>> adj1 = new ArrayList<>();

        int V1 = 3;

        for (int i = 0; i <= V1; i++) {
            adj1.add(new ArrayList<>());
        }

        adj1.get(1).add(2);
        adj1.get(2).add(1);

        adj1.get(2).add(3);
        adj1.get(3).add(2);

        System.out.println(cycleDFS(adj1));
    }
}
