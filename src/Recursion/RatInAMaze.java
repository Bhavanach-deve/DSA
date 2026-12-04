//Given a square binary matrix maze[][] containing values 0 and 1, find all possible paths for a rat to travel from the top-left cell to the bottom-right cell. The rat can move in four directions: up(U), down(D), left(L), and right(R).
//
//1 represents an open cell through which the rat can move.
//0 represents a blocked cell that cannot be traversed.
//The rat can move only through open cells and cannot visit the same cell more than once in a path. Return all valid paths as strings consisting of 'U', 'D', 'L', and 'R', representing the sequence of moves taken by the rat.
package Recursion;

import java.util.ArrayList;

public class RatInAMaze
{
    public static ArrayList<String> ratInMaze(int[][] maze)
    {
        ArrayList<String>result=new ArrayList<>();
        int n=maze.length;

        if(n==0 ||maze[0][0]==0 || maze[n-1][n-1]==0){
            return result;
        }

        boolean visited[][]=new boolean[n][n];

        int[]di={1,0,0,-1};
        int[] dj={0,-1,1,0};

        String []direction={"D","L","R","U"};
        solve(0,0,maze,n,visited,result,di,dj,direction,"");

        return result;
    }
    public static void solve(int i,int j,int[][]maze,int n,boolean[][]visited,ArrayList<String>result,int[]di,int[] dj,String[] direction,String path){
        // Destination reached
        if (i == n - 1 && j == n - 1) {
            result.add(path);
            return;
        }
        // Mark current cell as visited
        visited[i][j] = true;

        //Explore D,L,R,U
        for(int k=0;k<4;k++){
            int nextRow=i+di[k];
            int nextCol=j+dj[k];

            // Check boundaries, blocked cells and visited cells
            if(nextRow>=0 &&nextCol>=0 && nextRow<n && nextCol<n && maze[nextRow][nextCol]==1 &&  !visited[nextRow][nextCol]){
                solve(nextRow,nextCol,maze,n,visited,result,di,dj,direction,path+direction[k]);
            }
        }
        visited[i][j] = false;
    }

    public static void main(String[] args)
    {
        int[][] maze={{1,0,0,0},{1,1,0,1},{1,1,0,0},{0,1,1,1}};
        System.out.println(ratInMaze(maze));

    }

}
