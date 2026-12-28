//Given an undirected connected graph with V vertices numbered from 0 to V - 1, represented as an adjacency list adj[][],
// where adj[u] contains all vertices directly connected to vertex u.
//Find the diameter of the graph. Diameter of a graph is the number of edges in the longest path between any two vertices in the graph.
//Note: The graph does not contain any cycles.
package Graphs.Diameters;

import java.util.ArrayList;

public class DiameterofGraph
{
    public static int diameter(ArrayList<ArrayList<Integer>> adj)
    {
        int v=adj.size();
        int maxDiameter=0;

        for(int i=0;i<v;i++) {
            boolean vis[] = new boolean[v];
            int distance = dfs(i, vis, adj, 0);
            maxDiameter = Math.max(maxDiameter, distance);
        }


        return maxDiameter;
    }
    public static int dfs(int node,boolean[]vis,ArrayList<ArrayList<Integer>>adj,int count){
        vis[node]=true;
        int maxDistance=count;
        for(Integer it: adj.get(node)){
            if(vis[it]==false){
                int distance=dfs(it,vis,adj,count+1);

                maxDistance=Math.max(maxDistance,distance);
            }
        }
        return maxDistance;
    }


    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();

        int V=6;
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(0).add(4);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(1);
        adj.get(2).add(5);
        adj.get(3).add(1);
        adj.get(4).add(0);
        adj.get(5).add(2);
        System.out.println(diameter(adj));

    }
}
