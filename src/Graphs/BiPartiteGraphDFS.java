package Graphs;

import java.util.ArrayList;

public class BiPartiteGraphDFS
{
    public static boolean isBipartiteDFS(ArrayList<ArrayList<Integer>> adj){
        int v=adj.size();
        int color[]=new int[v];
        for(int i=0;i<v;i++){
            color[i]=-1;
        }
        for(int i=0;i<v;i++){
            if(color[i]==-1){
                if(dfs(i,0,adj,color)==false){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean dfs(int node,int col,ArrayList<ArrayList<Integer>>adj,int[]color){
        color[node]=col;
        for(int item:adj.get(node)){
            if(color[item]==-1){
                if(dfs(item,1-col,adj,color)==false){
                    return false;
                }
            }else if(color[item]==col){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int v=8;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<=v;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(1).add(2);
        adj.get(2).add(1);
        adj.get(2).add(3);
        adj.get(2).add(6);
        adj.get(3).add(2);
        adj.get(3).add(4);
        adj.get(4).add(3);
        adj.get(4).add(5);
        adj.get(4).add(7);
        adj.get(5).add(4);
        adj.get(5).add(6);
        adj.get(6).add(2);
        adj.get(6).add(5);
        adj.get(7).add(4);
        adj.get(7).add(8);
        adj.get(8).add(7);

        System.out.println("Is the given graph a bipartite? :"+isBipartiteDFS(adj));

        int v1=6;
        ArrayList<ArrayList<Integer>> adjs=new ArrayList<>();

        for(int i=0;i<=v1;i++){
            adjs.add(new ArrayList<>());
        }
        adjs.get(1).add(2);
        adjs.get(2).add(3);
        adjs.get(2).add(1);
        adjs.get(2).add(5);
        adjs.get(3).add(2);
        adjs.get(3).add(4);
        adjs.get(4).add(3);
        adjs.get(4).add(5);
        adjs.get(4).add(6);
        adjs.get(5).add(2);
        adjs.get(5).add(4);
        adjs.get(6).add(4);

        System.out.println("Is the given graph2 a bipartite? :"+isBipartiteDFS(adjs));

    }
}
