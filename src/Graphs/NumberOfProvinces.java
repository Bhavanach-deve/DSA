package Graphs;

import java.util.ArrayList;

public class NumberOfProvinces
{
    public static void dfs(int node, ArrayList<ArrayList<Integer>>adj,int vis[])
    {
        vis[node]=1;
        for(Integer it:adj.get(node)){
            if(vis[it]==0){
                dfs(it,adj,vis);
            }
        }
    }
    public static int numProvinces(ArrayList<ArrayList<Integer>> adj,int V)
    {
        int vis[]=new int[V+1];
        int count=0;
        for(int i=1;i<=V;i++){
            if(vis[i]==0){
                count++;
                dfs(i,adj,vis);
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int V=8;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(2);

        adj.get(4).add(5);
        adj.get(5).add(4);
        adj.get(5).add(6);
        adj.get(6).add(5);

        adj.get(7).add(8);
        adj.get(8).add(7);

        System.out.println(numProvinces(adj,V));

    }
}
