package Graphs.Basics;

import java.util.ArrayList;

public class GraphAdjacencyListTraversal
{
    public static ArrayList<ArrayList<Integer>>print(int V,int[][]edges)
    {
        ArrayList<ArrayList<Integer>> res=new ArrayList<>();
        for(int i=0;i<V;i++){
            res.add(new ArrayList<>());
        }

        for(int i=0;i< edges.length;i++)
        {
            int u=edges[i][0];
            int v=edges[i][1];

            res.get(u).add(v);
            res.get(v).add(u);

        }
        return res;
    }


   public static void main(String[] args)
   {
       int V=5;
       int edges[][]={
               {0,1},
               {0,4},
               {4,1},
               {4,3},
               {1,3},
               {1,2},
               {3,2}
       };
       System.out.println(print(V,edges));

    }
}
