/*
Given a binary matrix grid[][], find the total count of all cells containing 1 that are unable to move out of the grid through a path of adjacent 1s.

Adjacency means you can only move in four directions: Up, Down, Left, and Right.
Assume that the space immediately outside the grid is an open path. Any 1 located directly on the outer boundary of the grid (first row, last row, first column, or last column) can immediately step out, and any 1 connected to it can follow and also step out of the grid.
 */
package Graphs;

import java.util.LinkedList;
import java.util.Queue;

public class CountNoOfEnclaves
{
    public static int countOnes(int [][]grid)
    {
        int n=grid.length;
        int m=grid[0].length;
        int vis[][]=new int[n][m];
        int delrow[]={-1,0,1,0};
        int delcol[]={0,1,0,-1};
        Queue<int[]> q=new LinkedList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(i==0 || j==0 || i==n-1|| j==m-1 ){
                    if(grid[i][j]==1){
                        q.add(new int[] {i,j});
                        vis[i][j]=1;
                    }
                }
            }
        }

        while(!q.isEmpty()){
            int[] cell=q.poll();
            int row=cell[0];
            int col=cell[1];
            for(int i=0;i<4;i++){
                int newRow=row+delrow[i];
                int newCol=col+delcol[i];

                if(newRow>=0 && newRow<n && newCol>=0 && newCol<m && vis[newRow][newCol]==0 && grid[newRow][newCol]==1){
                    q.add(new int[] {newRow,newCol});
                    vis[newRow][newCol]=1;
                }
            }
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(vis[i][j]==0 && grid[i][j]==1){
                    count++;
                }
            }
        }
        return count;
    }


    public static void main(String[] args)
    {
        int[][] grid={{0,0,0,1,1},{0,0,1,1,0},{0,1,0,0,0},{0,1,1,0,0},{0,0,0,1,1}};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                System.out.print(grid[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The no.of enclaves are: "+countOnes(grid));

        int[][] grid2={{1, 1, 0, 0, 0, 1}, {0, 1, 1, 0, 1, 0}, {0, 0, 0, 1, 1, 0}, {0, 0, 0, 1, 1, 0}, {0, 1, 0, 1, 0, 0}, {1, 1, 0, 0, 0, 1}};
        for(int i=0;i<grid2.length;i++){
            for(int j=0;j<grid2[0].length;j++){
                System.out.print(grid2[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println();
        System.out.println("The no.of enclaves in this grid are: "+countOnes(grid2));


    }

}
