
package Graphs;

import java.util.*;

class Paired {
    int dist;
    int node;

    Paired(int dist, int node) {
        this.dist = dist;
        this.node = node;
    }
}

class Solution {

    public ArrayList<Integer> dijkstra(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src) {

        int V = adj.size();

        int[] distance = new int[V];

        Arrays.fill(distance, Integer.MAX_VALUE);

        PriorityQueue<Paired> pq =
                new PriorityQueue<>(
                        (a, b) -> Integer.compare(a.dist, b.dist)
                );

        distance[src] = 0;

        pq.add(new Paired(0, src));

        while (!pq.isEmpty()) {

            Paired current = pq.poll();

            int dis = current.dist;
            int node = current.node;

            // Skip outdated entries
            if (dis > distance[node]) {
                continue;
            }

            for (int i = 0; i < adj.get(node).size(); i++) {

                int adjNode = adj.get(node).get(i).get(0);
                int edgeWeight = adj.get(node).get(i).get(1);

                int newDist = dis + edgeWeight;

                if (newDist < distance[adjNode]) {

                    distance[adjNode] = newDist;

                    pq.add(new Paired(newDist, adjNode));
                }
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            ans.add(distance[i]);
        }

        return ans;
    }
}

public class DijkstrasAlgorithm {

    // Add an undirected weighted edge
    public static void addEdge(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int u, int v, int wt) {

        ArrayList<Integer> edge1 = new ArrayList<>();
        edge1.add(v);
        edge1.add(wt);

        adj.get(u).add(edge1);

        ArrayList<Integer> edge2 = new ArrayList<>();
        edge2.add(u);
        edge2.add(wt);

        adj.get(v).add(edge2);
    }

    public static void main(String[] args) {

        int V = 5;

        ArrayList<ArrayList<ArrayList<Integer>>> adj =
                new ArrayList<>();

        // Initialize adjacency list
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        // Construct the graph
        addEdge(adj, 0, 1, 4);
        addEdge(adj, 0, 2, 8);
        addEdge(adj, 1, 4, 6);
        addEdge(adj, 2, 3, 2);
        addEdge(adj, 3, 4, 10);

        int src = 0;

        Solution obj = new Solution();

        ArrayList<Integer> result = obj.dijkstra(adj, src);

        System.out.println("Shortest distances from source " + src);

        for (int i = 0; i < result.size(); i++) {
            System.out.println("Vertex " + i + " : " + result.get(i));
        }
    }
}
