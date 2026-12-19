//Given an undirected graph represented by its adjacency matrix mat[][] where,
//mat[i][j] = 1 indicates that there is an edge between vertex i and vertex j
//And mat[i][j] = 0 indicates no edge.
//Your task is to convert the given adjacency matrix into its corresponding adjacency list representation. In the resulting adjacency list,
// each element adj[i] should contain all vertices that are directly connected to vertex i.
package Graphs.Basics;

import java.util.ArrayList;

public class AdjacencyMatrixToList
{
    public static ArrayList<ArrayList<Integer>> matToAdj(int[][] mat)
    {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        int n = mat.length;
        int m = mat[0].length;
        for(int i = 0; i < n; i++){
            ArrayList<Integer> list = new ArrayList<>();
            for(int j = 0; j < m; j++){
                if(mat[i][j] == 1){
                    list.add(j);
                }
            }
            res.add(list);

        }
        return res;

    }

    public static void main(String[] args)
    {
        int[][] mat = {{0,1,0,1},{1,0,1,0},{0,1,0,1},{1,0,1,0}};

        System.out.println(matToAdj(mat));



    }
}
