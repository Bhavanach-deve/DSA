//Given a weighted graph with V vertices numbered from 0 to V-1 and edges, represented by a 2d array edges[][], where edges[i] = [u, v, w] represents a direct edge from node u to v having w edge weight. You are also given a source vertex src.
//
//Compute the shortest distances from the src to all other vertices.
// If a vertex is unreachable from the src, its distance should be marked as 108. Additionally, if the graph contains a negative weight cycle, return [-1] to indicate that shortest paths cannot be reliably computed.
package Graphs;

import java.util.ArrayList;

public class BellManFordAlgorithm
{
    public static ArrayList<Integer> bellmanFord(int V, int[][] edges, int src)
    {
        int[]dist=new int[V];
        for(int i=0;i<V;i++){
            dist[i]=(int)(1e8);
        }
        dist[src]=0;
        for(int i=0;i<V-1;i++){
            for(int[]edge:edges){
                int u=edge[0];
                int v=edge[1];
                int w=edge[2];

                if(dist[u]!=(int)1e8 && dist[u]+w<dist[v]){
                    dist[v]=dist[u]+w;
                }
            }
        }
        for(int[]edge:edges){
            int u=edge[0];
            int v=edge[1];
            int w=edge[2];

            if(dist[u]!=(int)1e8 && dist[u]+w<dist[v]){
                ArrayList<Integer>ans=new ArrayList<>();
                ans.add(-1);

                return ans;
            }
        }
        ArrayList<Integer> ans = new ArrayList<>();

        for (int d : dist) {
            ans.add(d);
        }
        return ans;
    }


    public static void main(String[] args)
    {
        int edges[][]={{1, 3, 2}, {4, 3, -1}, {2, 4, 1}, {1, 2, 1}, {0, 1, 5}};
        int V=5;
        int src=0;

        System.out.println(bellmanFord(V,edges,src));


    }
}
