package Graphs.Diameters;

import java.util.ArrayList;

public class DiameterOfGraphTwoDFSTraversals
{
    int maxDistance;
    int farthestNode;
    public int diameter(ArrayList<ArrayList<Integer>>adj){

        int v=adj.size();

        boolean vis[]=new boolean[v];
        maxDistance=0;
        farthestNode=0;

        dfs(0,vis,adj,0);

        int endpoint=farthestNode;

        vis=new boolean[v];
        maxDistance=0;

        dfs(endpoint,vis,adj,0);

        return maxDistance;


    }
    public void dfs(int node,boolean[]vis,ArrayList<ArrayList<Integer>>adj,int count){
        vis[node]=true;

        if(count>maxDistance){
            maxDistance=count;
            farthestNode=node;
        }
        for(Integer it: adj.get(node)){
            if(vis[it]==false){
                dfs(it,vis,adj,count+1);
            }
        }
    }

    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>>adj=new ArrayList<>();

        int V=6;
        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(0).add(4);
        adj.get(1).add(0);
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(1);
        adj.get(2).add(5);
        adj.get(3).add(1);
        adj.get(4).add(0);
        adj.get(5).add(2);

        DiameterOfGraphTwoDFSTraversals dia=new DiameterOfGraphTwoDFSTraversals();
        System.out.println(dia.diameter(adj));



    }
}
