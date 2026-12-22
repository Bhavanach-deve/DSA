//Given a binary matrix mat[][] containing values 0 and 1, and a source cell src[] and destination cell dest[], find the minimum number of steps required to reach the destination cell from the source cell. From any cell, you can move to its adjacent cells in the up, down, left, and right directions.
//1 represents a traversable cell.
//0 represents a blocked cell that cannot be visited.
//If the destination cannot be reached from the source, return -1.
package Graphs;

import java.util.LinkedList;
import java.util.Queue;

class together
{
    int dist;
    int row;
    int col;
    together(int dist,int row, int col)
    {
        this.dist=dist;
        this.row = row;
        this.col = col;
    }
}
public class ShortestDistanceInABinaryMaze
{
    public static int shortestPath(int[][] mat, int[] src, int[] dest)
    {
        if(mat[src[0]][src[1]]==0 ||mat[dest[0]][dest[1]]==0){
            return -1;
        }
        if (src[0] == dest[0] && src[1] == dest[1]) {
            return 0;
        }

        Queue<together> q = new LinkedList<together>();
        int n=mat.length;
        int m=mat[0].length;
        int dist[][]=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }
        dist[src[0]][src[1]]=0;
        q.add(new together(0,src[0],src[1]));



        int dr[]={-1,0,1,0};
        int dc[]={0,1,0,-1};

        while(!q.isEmpty()){
            together curr=q.poll();

            int dis=curr.dist;
            int r=curr.row;
            int c=curr.col;

            for(int i=0;i<4;i++){
                int newr=r+dr[i];
                int newc=c+dc[i];

                if(newr>=0&&newr<n&&newc>=0&&newc<m && mat[newr][newc]==1 && dis+1<dist[newr][newc]) {
                    dist[newr][newc] = dis + 1;

                    if (newr == dest[0] && newc == dest[1]) {
                        return dis + 1;
                    }
                    q.add(new together(1 + dis, newr, newc));
                }
            }
        }
        return -1;

    }

    public static void main(String[] args)
    {

        int[][] mat = {{1,1,1,1},{1,1,0,1},{1,1,1,1},{1,1,0,0},{1,0,0,1}};
        int src[]={0,1};
        int des[]={2,2};
        System.out.println(shortestPath(mat, src, des));

    }
}
