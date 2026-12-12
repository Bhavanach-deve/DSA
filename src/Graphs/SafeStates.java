// Given a directed graph represented by an adjacency list adj[][], where adj[u] contains all vertices reachable from vertex u through a directed edge, find all the safe nodes in the graph.
//A terminal node is a vertex with no outgoing edges.
//A vertex is called safe if every possible path starting from it eventually reaches a terminal node. All terminal nodes are also considered safe nodes.
//Return all safe nodes in sorted order.

package Graphs;

import java.util.ArrayList;

public class SafeStates
{
    public static ArrayList<Integer> safeNodes(ArrayList<ArrayList<Integer>> adj)
    {
        int n=adj.size();
        int vis[]=new int[n];
        int pathVis[]=new int[n];
        int check[]=new int[n];

        for(int i=0;i<n;i++){
            if(vis[i]==0){
                dfsCheck(i,adj,vis,pathVis,check);
            }
        }
        ArrayList<Integer> safeNodes=new ArrayList<>();
        for(int i=0;i<n;i++){
            if(check[i]==1){
                safeNodes.add(i);
            }
        }
        return safeNodes;
    }
    public static boolean dfsCheck(int node,ArrayList<ArrayList<Integer>>adj,int vis[],int pathVis[],int check[])
    {
        vis[node] = 1;
        check[node]=0;
        pathVis[node]=1;

        for(int it:adj.get(node)){
            if(vis[it]==0){
                if(dfsCheck(it,adj,vis,pathVis,check)==true)
                    return true;
            }
            else if(pathVis[it]==1){
                return true;
            }
        }
        check[node]=1;
        pathVis[node]=0;
        return false;
    }
    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<5;i++){
            adj.add(new ArrayList<>());
        }

        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(1).add(4);
        adj.get(2).add(3);
        adj.get(3).add(4);


        System.out.println("The safe nodes are: "+safeNodes(adj));

    }
}
