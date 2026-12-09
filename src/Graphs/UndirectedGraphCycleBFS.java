/*
Given an undirected graph with V vertices numbered from 0 to V - 1, represented by an adjacency
list adj[][], where adj[u] contains all vertices adjacent to vertex u, find if the graph contains a cycle.

Return true if the graph contains a cycle; otherwise, return false.

Note: The graph may consist of multiple connected components.
 */
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Pairss{
	int index;
    int parent;
    Pairss(int index,int parent){
        this.index=index;
        this.parent=parent;
    }
}
public class UndirectedGraphCycleBFS
{
    public static boolean isCycle(ArrayList<ArrayList<Integer>>adj)
    {
        int V=adj.size();
        boolean[] visited = new boolean[V+1];

        for(int i=0;i<V;i++){
            visited[i]=false;
        }
        for(int i=1;i<V;i++){
            if(!visited[i]){
                if(checkforCycle(i,V,adj,visited)){
                    return true;
                }
            }
        }
        return false;
    }
    public static boolean checkforCycle(int src,int V,ArrayList<ArrayList<Integer>> adj,boolean[] visited){
        visited[src]=true;

        Queue<Pairss> q=new LinkedList<>();
        q.add(new Pairss(src,-1));

        while(!q.isEmpty()){
            int node=q.peek().index;
            int p=q.peek().parent;
            q.remove();

            for(int adjNode:adj.get(node)){
                if(visited[adjNode]==false){
                    visited[adjNode]=true;
                    q.add(new Pairss(adjNode,node));
                }else if(p!=adjNode){
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int V=7;
        for(int i=0;i<=V;i++){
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

        System.out.println(isCycle(adj));


    }
}
