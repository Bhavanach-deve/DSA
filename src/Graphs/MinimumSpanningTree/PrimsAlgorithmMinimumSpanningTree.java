package Graphs.MinimumSpanningTree;

import java.util.ArrayList;
import java.util.PriorityQueue;

class Pair{
    int node;
    int distance;

    public Pair(int distance,int node){
        this.distance=distance;
        this.node=node;
    }
}

public class PrimsAlgorithmMinimumSpanningTree
{
    public static int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj)
    {
        PriorityQueue<Pair>pq=new PriorityQueue<Pair>((x,y)->x.distance-y.distance);

        int V= adj.size();
        int[]vis=new int[V];

        pq.add(new Pair(0,0));
        int sum=0;

        while(pq.size()>0){
            int wt=pq.peek().distance;
            int node=pq.peek().node;
            pq.remove();

            if(vis[node]==1){
                continue;
            }
            vis[node]=1;
            sum+=wt;

            for(int i=0;i<adj.get(node).size();i++){
                int edn=adj.get(node).get(i).get(1);
                int adjNode=adj.get(node).get(i).get(0);
                if(vis[adjNode]==0){
                    pq.add(new Pair(edn,adjNode));
                }
            }
        }
        return sum;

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
        ArrayList<ArrayList<ArrayList<Integer>>> adj=new ArrayList<>();
        int v=3;
        for(int i=0;i<v;i++){
            adj.add(new ArrayList<>());
        }
        addEdge(adj, 0, 1, 5);
        addEdge(adj, 0, 2, 1);
        addEdge(adj, 1, 2, 3);

        System.out.println(primMST(adj));

    }
}
