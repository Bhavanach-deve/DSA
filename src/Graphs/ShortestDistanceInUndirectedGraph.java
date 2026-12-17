//Given an undirected graph with V vertices numbered from 0 to V-1 represented by an adjacency list adj[][],
// where adj[i] contains all vertices adjacent to vertex i, given two vertices src and dest,
// find the length of the shortest path from src to dest.
// If there is no path between src and dest, return -1.
//Note: All edges have a unit weight of 1.

package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class ShortestDistanceInUndirectedGraph
{
    public static int shortestPath(ArrayList<ArrayList<Integer>> adj, int src, int dest)
    {
        int v=adj.size();
        int dist[]=new int[v];
        for(int i=0;i<v;i++)
        {
            dist[i]=Integer.MAX_VALUE;
        }
        dist[src]=0;

        Queue<Integer> q=new LinkedList<>();
        q.add(src);

        while(!q.isEmpty())
        {
            int node=q.poll();
            for(int i:adj.get(node)){
                if(dist[node]+1<dist[i])
                {
                    dist[i]=dist[node]+1;
                    q.add(i);
                }
            }
        }
        if(dist[dest]==Integer.MAX_VALUE)
            return -1;

        return dist[dest];
    }


    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        int v=9;
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(0).add(3);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(1);
        adj.get(2).add(6);
        adj.get(3).add(0);
        adj.get(3).add(1);
        adj.get(3).add(4);
        adj.get(4).add(3);
        adj.get(4).add(5);
        adj.get(5).add(4);
        adj.get(5).add(6);
        adj.get(6).add(2);
        adj.get(6).add(5);
        adj.get(6).add(7);
        adj.get(6).add(8);
        adj.get(7).add(6);
        adj.get(7).add(8);
        adj.get(8).add(6);
        adj.get(8).add(7);

        System.out.println(shortestPath(adj,0,8));

        ArrayList<ArrayList<Integer>> adj2=new ArrayList<>();

        for(int i=0;i<4;i++){
            adj2.add(new ArrayList<>());
        }
        adj2.get(0).add(3);
        adj2.get(1).add(3);
        adj2.get(2);
        adj2.get(3).add(0);
        adj2.get(3).add(1);

        System.out.println(shortestPath(adj2,3,2));




    }
}
