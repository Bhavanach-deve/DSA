/*
Given a connected undirected graph containing V vertices represented by a 2-d adjacency list adj[][],
where each adj[i] represents the list of vertices connected to vertex i.
Perform a Depth First Search (DFS) traversal starting from vertex 0,
visiting vertices from left to right as per the given adjacency list,
and return a list containing the DFS traversal of the graph.
 */
package Graphs;

import java.util.ArrayList;

public class DFSofGraph
{
    public static ArrayList<Integer> dfsOfGraph(ArrayList<ArrayList<Integer>> adj){
        boolean[] visited = new boolean[adj.size()];
        visited[1] = true;
        ArrayList<Integer> res = new ArrayList<>();
        dfs(1,visited,adj,res);
        return res;
    }

    private static void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> res)
    {
        visited[node] = true;
        res.add(node);
        for(Integer it:adj.get(node)){
            if(!visited[it]){
                dfs(it,visited,adj,res);
            }
        }
    }

    public static void main(String[] args)
    {
        int V=8;
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<=V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(5);
        adj.get(2).add(6);
        adj.get(3).add(7);
        adj.get(3).add(4);
        adj.get(3).add(1);
        adj.get(4).add(3);
        adj.get(4).add(8);
        adj.get(5).add(2);
        adj.get(6).add(2);
        adj.get(7).add(3);
        adj.get(7).add(8);
        adj.get(8).add(4);
        adj.get(8).add(7);

        System.out.println(dfsOfGraph(adj));

    }
}
