// Given a Directed Acyclic Graph (DAG) with V vertices numbered from 0 to V - 1,
// represented by an adjacency list adj[][], return a topological ordering of its vertices.
//
//A topological ordering is a linear ordering of vertices such that for every directed edge u -> v, vertex u appears before vertex v in the ordering.
//
//Note: Multiple valid topological orderings may exist. Any valid ordering is accepted. The output is true if the returned ordering is valid; otherwise, it is false.

package Graphs;

import java.util.ArrayList;
import java.util.Stack;

public class TopologicalSort
{
    public static void dfs(int node,int vis[],Stack<Integer>st,ArrayList<ArrayList<Integer>>adj){
        vis[node]=1;
        for(int it:adj.get(node)){
            if(vis[it]==0) {
                dfs(it, vis,st,adj);
            }
        }
        st.push(node);
    }


    public static ArrayList<Integer> topoSort(ArrayList<ArrayList<Integer>> adj)
    {
        int v=adj.size();
        int vis[]=new int[v];

        Stack<Integer> stack=new Stack<>();
        for(int i=0;i<v;i++)
        {
            if(vis[i]==0){
                dfs(i,vis,stack,adj);
            }
        }
        ArrayList<Integer> result=new ArrayList<>();
        while(!stack.isEmpty())
        {
            result.add(stack.pop());
        }
        return result;
    }


   public static void main(String[] args)
   {
       ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
       for(int i=0;i<=5;i++){
           adj.add(new ArrayList<>());
       }
       adj.get(1).add(3);
       adj.get(2).add(3);
       adj.get(4).add(0);
       adj.get(4).add(1);
       adj.get(5).add(0);
       adj.get(5).add(2);

       System.out.println("The topological sort for the given graph is: "+topoSort(adj));
    }
}
