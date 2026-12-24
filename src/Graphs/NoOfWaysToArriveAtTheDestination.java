// Given an undirected weighted graph with V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][][],
// where each adj[u] contains pairs [v, t] indicating an edge between vertices u and v with travel time t.
//Find the number of distinct paths from vertex 0 to vertex V - 1 that have the minimum total travel time.
// Return 0 if vertex V - 1 is unreachable from vertex 0.

package Graphs;

import java.util.ArrayList;
import java.util.PriorityQueue;

class Pairing{
    int dist;
    int node;
    public Pairing(int dist,int node){
        this.dist=dist;
        this.node=node;
    }
}
public class NoOfWaysToArriveAtTheDestination
{
    public static int countShortesPaths(ArrayList<ArrayList<ArrayList<Integer>>> adj)
    {
        int V=adj.size();
        PriorityQueue<Pairing> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.dist, b.dist));

        int dist[]=new int[V];
        int ways[]=new int[V];

        for(int i=0;i<V;i++){
            dist[i]=Integer.MAX_VALUE;
            ways[i]=0;
        }
        dist[0]=0;
        ways[0]=1;

        pq.add(new Pairing(0,0));
        int mod=Integer.MAX_VALUE;
        while(!pq.isEmpty()){
            int dis=pq.peek().dist;
            int node=pq.peek().node;
            pq.remove();

            for(int i=0;i<adj.get(node).size();i++){
                int adjNode = adj.get(node).get(i).get(0);
                int distance = adj.get(node).get(i).get(1);

                if(dis+distance<dist[adjNode]){
                    dist[adjNode]=dis+distance;
                    pq.add(new Pairing(dis+distance,adjNode));
                    ways[adjNode]=ways[node];
                }else if(dis+distance==dist[adjNode]){
                    ways[adjNode]=(ways[adjNode]+ways[node])%mod;
                }
            }
        }
        return ways[V-1]%mod;

    }
    public static void addEdge(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int u, int v, int wt) {

        ArrayList<Integer> edge1 = new ArrayList<>();
        edge1.add(v);
        edge1.add(wt);

        adj.get(u).add(edge1);

        ArrayList<Integer> edge2 = new ArrayList<>();
        edge2.add(u);
        edge2.add(wt);

        adj.get(v).add(edge2);
    }


    public static void main(String[] args)
    {
        int V=4;
        ArrayList<ArrayList<ArrayList<Integer>>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        addEdge(adj, 0, 1, 2);
        addEdge(adj, 0, 3, 5);
        addEdge(adj, 1, 2, 3);
        addEdge(adj, 1, 3, 3);
        addEdge(adj, 2, 3, 4);
        addEdge(adj, 2, 3, 4);

        System.out.println(countShortesPaths(adj));



    }
}
