package Graphs.Basics;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class MinimumEdgesBWTwoVertices
{
    public static int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v)
    {
        int a=adj.size();

        int dist[]=new int[a];
        Arrays.fill(dist,-1);

        Queue<Integer> q=new LinkedList<>();
        dist[u]=0;
        q.add(u);
        while(!q.isEmpty()){
            int node=q.poll();
            for(int i:adj.get(node)){
                if(dist[i]==-1){
                    dist[i]=dist[node]+1;

                    if(i==v){
                        return dist[i];
                    }
                    q.add(i);
                }
            }
        }
        return -1;


    }

    public static void main(String[] args)
    {



        ArrayList<ArrayList<Integer>> adj = new ArrayList<ArrayList<Integer>>();
        int v=6;
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(3).add(2);
        adj.get(3).add(4);
        adj.get(3).add(5);
        adj.get(4).add(3);
        adj.get(4).add(5);
        adj.get(5).add(3);
        adj.get(5).add(4);

        System.out.println(minEdges(adj,2,5));

    }
}
