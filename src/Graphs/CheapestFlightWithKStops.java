package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

class Pairs{
    int node;
    int dist;
    public Pairs(int node, int dist){
        this.node = node;
        this.dist = dist;
    }
}
class Tuple{
    int stops;
    int node;
    int cost;
    public Tuple(int stops ,int node, int cost) {
        this.stops=stops;
        this.node=node;
        this.cost=cost;
    }
}
public class CheapestFlightWithKStops
{
    public static int findCheapestCost(int V, int[][] edges, int src, int dst, int k)
    {
        ArrayList<ArrayList<Pairs>> adj = new ArrayList<>();

        for(int i = 0; i < V; i++){
            adj.add(new ArrayList<>());
        }
        int m=edges.length;
        for(int i=0;i<m;i++){
            adj.get(edges[i][0]).add(new Pairs(edges[i][1],edges[i][2]));
        }
        Queue<Tuple> q = new LinkedList<>();
        q.add(new Tuple(0,src,0));
        int[]dist=new int[V];

        for(int i=0;i<V;i++){
            dist[i]=Integer.MAX_VALUE;
        }
        dist[src]=0;

        while(!q.isEmpty()){
            Tuple it=q.poll();
            int stops=it.stops;
            int node=it.node;
            int cost=it.cost;

            if(stops>k){
                continue;
            }
            for(Pairs item:adj.get(node)){
                int adjNode=item.node;
                int co=item.dist;

                if(cost+co<dist[adjNode] && stops<=k){
                    dist[adjNode]=cost+co;
                    q.add(new Tuple(stops+1,adjNode,cost+co));
                }
            }

        }
        if(dist[dst]==Integer.MAX_VALUE){
            return -1;
        }
        return dist[dst];

    }


    public static void main(String[] args)
    {
        int V=6;
        int[][]edges={{0,1,10},{1,2,20},{1,3,10},{2,5,30},{3,4,10},{4,5,10}};
        int src=0;
        int dst=5;
        int k=2;
        System.out.println(findCheapestCost(V,edges,src,dst,k));


    }
}
