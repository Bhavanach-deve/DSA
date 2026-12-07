//Given a connected undirected graph containing V vertices, represented by a 2-d adjacency list adj[][], where each adj[i] represents the list of vertices connected to vertex i.

//Perform a Breadth First Search (BFS) traversal starting from vertex 0, visiting vertices from left to right according to the given adjacency list, and return a list containing the BFS traversal of the graph.
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFSofGraphs
{
    public static ArrayList<Integer> bfs(ArrayList<ArrayList<Integer>> adj)
    {
        int n=adj.size();
        ArrayList<Integer>bfs=new ArrayList<>();
        boolean[] visited=new boolean[n];
        Queue<Integer> q=new LinkedList<>();

        q.add(1);
        visited[1]=true;

        while(!q.isEmpty())
        {
            Integer node=q.poll();
            bfs.add(node);

            for(Integer it:adj.get(node)){
                if(!visited[it]){
                    visited[it]=true;
                    q.add(it);
                }
            }
        }
        return bfs;

    }

    public static void main(String[] args)
    {
        int V=9;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();
        for(int i=0;i<=V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(1).add(6);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(2).add(4);
        adj.get(3).add(2);
        adj.get(4).add(2);
        adj.get(4).add(5);
        adj.get(5).add(4);
        adj.get(5).add(8);
        adj.get(6).add(1);
        adj.get(6).add(7);
        adj.get(6).add(9);
        adj.get(7).add(6);
        adj.get(7).add(8);
        adj.get(8).add(7);
        adj.get(8).add(5);
        adj.get(9).add(6);

        System.out.println(bfs(adj));

    }
}
