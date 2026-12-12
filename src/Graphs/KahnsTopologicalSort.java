
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class KahnsTopologicalSort {

    public static ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj) {

        int v = adj.size();

        // Step 1: Calculate indegree
        int indegree[] = new int[v];

        for(int i = 0; i < v; i++) {
            for(int it : adj.get(i)) {
                indegree[it]++;
            }
        }

        // Step 2: Add vertices with indegree 0
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < v; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 3: BFS
        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            // Step 4: Reduce indegree of neighbors
            for(int it : adj.get(node)) {

                indegree[it]--;

                if(indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        // Step 5: Cycle detection
        if(ans.size() != v) {
            System.out.println("Cycle detected! Topological sort not possible.");
            return new ArrayList<>();
        }

        return ans;
    }

    public static void main(String[] args) {

        int v = 6;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(1).add(3);
        adj.get(2).add(3);
        adj.get(4).add(0);
        adj.get(4).add(1);
        adj.get(5).add(0);
        adj.get(5).add(2);

        System.out.println("Kahn's Topological Sort: " + topoSort(adj));
    }
}
