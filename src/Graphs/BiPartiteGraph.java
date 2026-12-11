//Given an undirected graph represented by an adjacency list adj[][], check whether the graph is bipartite or not.
//
//A bipartite graph is a graph whose vertices can be colored using two colors such that no two adjacent vertices have the same color. Equivalently, the vertices can be divided into two disjoint sets such that:
//
//Every edge connects a vertex from one set to a vertex in the other set.
//No edge connects two vertices within the same set.

package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BiPartiteGraph
{
    public static boolean checkBFS(int node,int V,ArrayList<ArrayList<Integer>> adj,int[]color)
    {
        Queue<Integer> q = new LinkedList<>();
        q.add(node);
        color[node]=0;
        while(!q.isEmpty())
        {
            int nodes=q.peek();
            q.remove();

            for(Integer i:adj.get(nodes)){
                if(color[i]==-1){
                    color[i]=1-color[nodes];
                    q.add(i);
                }
                else{
                    if(color[i]==color[nodes]){
                        return false;
                    }
                }
            }
        }
        return true;
    }
    public static boolean isBipartite(ArrayList<ArrayList<Integer>> adj){
        int V=adj.size();
        int []color=new int[V];
        for(int i=0;i<V;i++){
            color[i]=-1;
        }
        for(int i=0;i<V;i++){
            if(color[i]==-1){
                if(checkBFS(i,V,adj,color)==false){
                    return false;
                }
            }
        }
        return true;

    }



    public static void main(String[] args)
    {
        int v=8;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<=v;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(2).add(6);
        adj.get(3).add(2);
        adj.get(3).add(4);
        adj.get(4).add(3);
        adj.get(4).add(5);
        adj.get(4).add(7);
        adj.get(5).add(4);
        adj.get(5).add(6);
        adj.get(6).add(2);
        adj.get(6).add(5);
        adj.get(7).add(4);
        adj.get(7).add(8);
        adj.get(8).add(7);

        System.out.println("Is the given graph a bipartite? :"+isBipartite(adj));

        int v1=6;
        ArrayList<ArrayList<Integer>> adjs=new ArrayList<>();

        for(int i=0;i<=v1;i++){
            adjs.add(new ArrayList<>());
        }
        adjs.get(1).add(2);
        adjs.get(2).add(3);
        adjs.get(2).add(1);
        adjs.get(2).add(5);
        adjs.get(3).add(2);
        adjs.get(3).add(4);
        adjs.get(4).add(3);
        adjs.get(4).add(5);
        adjs.get(4).add(6);
        adjs.get(5).add(2);
        adjs.get(5).add(4);
        adjs.get(6).add(4);

        System.out.println("Is the given graph2 a bipartite? :"+isBipartite(adjs));




    }
}
