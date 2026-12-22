//Given an undirected graph with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], where adj[i] contains the vertices adjacent to vertex i.
//Return the total number of edges present in the graph.

package Graphs.Basics;

import java.util.ArrayList;

public class CountEdgesInGraph
{
    public static int countEdges(ArrayList<ArrayList<Integer>> adj)
    {
        int count = 0;

        for (int i = 0; i < adj.size(); i++) {

            count += adj.get(i).size();

        }

        return count / 2;

    }


   public static void main(String[] args)
   {
       ArrayList<ArrayList<Integer>>adj=new ArrayList<>();

       for(int i=0;i<5;i++){
           adj.add(new ArrayList<>());
       }
       adj.get(0).add(1);
       adj.get(0).add(2);
       adj.get(1).add(0);
       adj.get(1).add(2);
       adj.get(2).add(0);
       adj.get(2).add(1);
       adj.get(2).add(3);
       adj.get(3).add(2);
       System.out.println(countEdges(adj));

    }
}
