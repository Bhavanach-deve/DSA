//Given an undirected graph containing V vertices numbered from 0 to V - 1, represented by a 2D adjacency list adj[][], where each adj[i] represents the list of vertices connected to vertex i. You are also given two vertices u and v. Determine whether there is a direct edge between u and v in the graph.

package Graphs.Basics;

import java.util.ArrayList;

public class DirectEdgeBWToVertices
{
    public static boolean checkEdge(ArrayList<ArrayList<Integer>> adj, int u, int v)
    {
        return adj.get(u).contains(v);

    }



    public static void main(String[] args)
    {
        int V=5;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i = 0; i<=V; i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(0).add(3);
        adj.get(0).add(4);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(4);
        adj.get(3).add(0);
        adj.get(4).add(0);
        adj.get(4).add(2);

        System.out.println(checkEdge(adj,0,3));
    }
}
