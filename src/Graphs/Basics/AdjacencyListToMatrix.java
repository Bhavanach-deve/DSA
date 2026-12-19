// Given a directed graph in the form of an adjacency list adj[][], where each element adj[i] contains a list of all vertices adjacent to vertex i.
//
//Your task is to convert this adjacency list into an adjacency matrix representation.

package Graphs.Basics;

import java.util.ArrayList;

public class AdjacencyListToMatrix
{
    public static int[][] adjToMat(ArrayList<ArrayList<Integer>> adj)
    {
        int V = adj.size();
        int[][] matrix = new int[V][V];

        for(int i = 0; i < V; i++){
            for(int it: adj.get(i)){
                matrix[i][it] = 1;
            }
        }
        return matrix;
    }

    public static void main(String[] args)
    {
        int v=4;
        ArrayList<ArrayList<Integer>> adj=new ArrayList<>();

        for(int i=0;i<v;i++)
        {
            adj.add(new ArrayList<>());

        }
        adj.get(0).add(1);
        adj.get(0).add(3);
        adj.get(1).add(2);
        adj.get(3).add(2);

        int[][] result = adjToMat(adj);

        for(int i = 0; i < v; i++)
        {
            for(int j = 0; j < v; j++)
            {
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

    }
}
