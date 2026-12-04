//Given an undirected graph consisting of V vertices numbered from 0 to V - 1, represented by an adjacency list adj[][], and an integer m, check whether the graph can be colored using at most m different colors such that no two adjacent vertices have the same color.
package Recursion.NQueensSudokuSolver;

import java.util.ArrayList;

public class MColours
{
    public static boolean isSafe(ArrayList<ArrayList<Integer>> adj,int[]color,int node, int col){
        for(int neighbour:adj.get(node)){
            if(color[neighbour]==col){
                return false;
            }
        }
        return true;
    }

    public static boolean solve(ArrayList<ArrayList<Integer>> adj,int[]color,int node,int m,int V){
        if(node==V){
            return true;
        }
        for(int col=1;col<=m;col++){
            if(isSafe(adj,color,node,col)){
                //choose
                color[node]=col;
                //Explore
                if(solve(adj,color,node+1,m,V)){
                    return true;
                }
                //undo
                color[node]=0;
            }
        }
        return false;
    }
    public static boolean graphColoring(ArrayList<ArrayList<Integer>>adj, int m){
        int V=adj.size();
        int color[]=new int[V];

        return solve(adj,color,0,m,V);
    }

    public static void main(String[] args)
    {
        int V=4;
        int m=3;

        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<V;i++){
            adj.add(new ArrayList<>());
        }
        adj.get(0).add(1);
        adj.get(1).add(0);

        adj.get(0).add(2);
        adj.get(2).add(0);

        adj.get(1).add(3);
        adj.get(3).add(1);

        adj.get(2).add(3);
        adj.get(3).add(2);

        boolean result=graphColoring(adj,m);

        if(result){
            System.out.println("Graph can be colored using "+m+" colors.");
        }
        else{
            System.out.println("Graph cannot be colored using "+m+" colors.");
        }
    }
}
