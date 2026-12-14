package Graphs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.Queue;

public class SafeStatesBFSTopo
{
   public static ArrayList<Integer> safe(int V, ArrayList<ArrayList<Integer>> adj)
   {
       ArrayList<ArrayList<Integer>> adjRev=new ArrayList<>();
       for(int i=0;i<V;i++)
       {
           adjRev.add(new ArrayList<>());
       }
       int indegree[]=new int[V];
       for(int i=0;i<V;i++){

           for(int it:adj.get(i))
           {
               adjRev.get(it).add(i);
               indegree[i]++;
           }
       }
       Queue<Integer> q=new LinkedList<>();
       ArrayList<Integer>safeNodes=new ArrayList<>();
       for(int i=0;i<V;i++){
           if(indegree[i]==0)
           {
               q.add(i);
           }
       }
       while(!q.isEmpty())
       {
           int node=q.poll();
           safeNodes.add(node);
           for(int it:adjRev.get(node))
           {
               indegree[it]--;
               if(indegree[it]==0)
               {
                   q.add(it);
               }
           }
       }
       Collections.sort(safeNodes);
       return safeNodes;

   }

    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int v=12;
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(2).add(4);
        adj.get(3).add(4);
        adj.get(3).add(5);
        adj.get(4).add(6);
        adj.get(5).add(6);
        adj.get(6).add(7);
        adj.get(8).add(1);
        adj.get(8).add(9);
        adj.get(9).add(10);
        adj.get(10).add(8);
        adj.get(11).add(9);

        System.out.println(safe(v,adj));

    }
}
