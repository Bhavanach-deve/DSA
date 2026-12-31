package Graphs.DisjointSet;

import java.util.Arrays;

class Disjoint{
    int []parent;
    int []rank;

    public Disjoint(int n){
        parent=new int[n];
        rank=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            rank[i]=0;
        }
    }
    //Find ultimate parent using path compression
    public int findUPar(int node)
    {
        if(node==parent[node]){
            return node;
        }
        return parent[node]=findUPar(parent[node]);

    }

    //Union by rank
    public void unionByRank(int u,int v){
        int ulp_u=findUPar(u);
        int ulp_v=findUPar(v);

        if(ulp_u==ulp_v){
            return;
        }
        if(rank[ulp_u]<rank[ulp_v]){
            parent[ulp_u]=ulp_v;
        }else if(rank[ulp_v]<rank[ulp_u])
        {
            parent[ulp_v]=ulp_u;
        }else{
            parent[ulp_v]=ulp_u;
            rank[ulp_u]++;
        }
    }
}
public class KruskalAlgorithm
{
    public static int kruskalMST(int V,int[][]edges){
        //Sorting edges based on their weights
        Arrays.sort(edges,(a, b)->Integer.compare(a[2],b[2]));

        Disjoint ds=new Disjoint(V);

        int sum=0;
        int edgeCount=0;

        for(int i=0;i< edges.length;i++){
            int u=edges[i][0];
            int v=edges[i][1];
            int wt=edges[i][2];

            //Check whether adding the edge creates a cycle
            if(ds.findUPar(u)!=ds.findUPar(v)){
                sum+=wt;

                ds.unionByRank(u,v);
                edgeCount++;

                if(edgeCount==V-1){
                    break;
                }
            }
        }
        return sum;
    }


    public static void main(String[] args)
    {
        int V=9;
        int edges[][]={{0,1,4},{0,7,8},{1,7,11},{1,2,8},{7,8,7},{7,6,1},{6,5,2},{2,8,2},{8,6,6},{2,5,4},{2,3,7},{3,5,14},{3,4,9},{4,5,10}};
        System.out.println(kruskalMST(V,edges));

    }
}
