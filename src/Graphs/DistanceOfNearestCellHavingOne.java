/*
Given a binary grid[][], where each cell contains either 0 or 1, find the distance of the nearest 1 for every cell in the grid.
The distance between two cells (i1, j1)  and (i2, j2) is calculated as |i1 - i2| + |j1 - j2|.
You need to return a matrix of the same size, where each cell (i, j) contains the minimum distance from grid[i][j] to the nearest cell having value 1.

Note: It is guaranteed that there is at least one cell with value 1 in the grid.
 */
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class DistanceOfNearestCellHavingOne
{
    public static ArrayList<ArrayList<Integer>> nearest(int[][] grid)
    {
        int n=grid.length;
        int m=grid[0].length;
        boolean vis[][]=new boolean[n][m];
        int distance[][]=new int[n][m];

        Queue<int[]>q=new LinkedList<>();

        // Four directions: Up, Right, Down, Left
        int[] delRow = {-1, 0, 1, 0};
        int[] delCol = {0, 1, 0, -1};

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++)
            {
                if(grid[i][j]==1)
                {
                    q.add(new int[]{i,j});
                    vis[i][j]=true;
                    distance[i][j]=0;

                }

            }
        }
        //Perform multi-source BFS
        while(!q.isEmpty()){
            int[]cell=q.poll();
            int row=cell[0];
            int col=cell[1];

            for(int i=0;i<4;i++){
                int newRow=row+delRow[i];
                int newCol=col+delCol[i];

                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m){
                    if(!vis[newRow][newCol]){
                        vis[newRow][newCol]=true;
                        distance[newRow][newCol]=distance[row][col]+1;

                        q.add(new int[]{newRow,newCol});
                    }
                }
            }
        }
        //Convert int[][] to required ArrayList<ArrayList<Integer>>
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();

        for (int i = 0; i < n; i++) {

            ArrayList<Integer> temp = new ArrayList<>();

            for (int j = 0; j < m; j++) {

                temp.add(distance[i][j]);
            }

            ans.add(temp);
        }

        return ans;

    }

    public static void main(String[] args)
    {
        int[][] grid = new int[3][3];
        grid[0][0] = 0;
        grid[0][1] = 0;
        grid[0][2] = 0;
        grid[1][0] = 0;
        grid[1][1] = 1;
        grid[1][2] = 0;
        grid[2][0] = 1;
        grid[2][1] = 0;
        grid[2][2] = 1;

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The nearest ones! "+nearest(grid));



    }

}
