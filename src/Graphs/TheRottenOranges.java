/*
Given a matrix mat[][], where each cell in the matrix can have values 0, 1 or 2 which has the following meaning:
0 : Empty cell
1 : Cell have fresh oranges
2 : Cell have rotten oranges

Determine the minimum time required so that all the oranges become rotten.
A rotten orange at index (i, j) can rot other fresh orange at indexes
(i-1, j), (i+1, j), (i, j-1), (i, j+1) (up, down, left and right) in a unit time.
 */
package Graphs;

import java.util.LinkedList;
import java.util.Queue;

class Pair{
    int row;
    int col;
    int time;
    Pair(int row,int col,int time){
        this.row=row;
        this.col=col;
        this.time=time;
    }
}


public class TheRottenOranges
{
    public static int rotOranges(int mat[][])
    {
        int n=mat.length;
        int m=mat[0].length;

        Queue<Pair> q=new LinkedList<>();

        int[][]visited=new int[n][m];

        int cntFresh=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(mat[i][j]==2)
                {
                    q.add(new Pair(i,j,0));
                    visited[i][j]=2;
                }else{
                    visited[i][j]=0;
                }
                if(mat[i][j]==1){
                    cntFresh++;
                }
            }
        }
        int Mintime=0;
        int drow[]={-1,0,+1,0};
        int dcol[]={0,1,0,-1};
        int count=0;
        while(!q.isEmpty()){
            int r=q.peek().row;
            int c=q.peek().col;
            int time=q.peek().time;
            Mintime=Math.max(Mintime,time);
            q.remove();
            for(int i=0;i<4;i++){
                int nrow=r+drow[i];
                int ncol=c+dcol[i];
                if(nrow>=0 && ncol>=0 && nrow<n && ncol<m && visited[nrow][ncol]==0 && mat[nrow][ncol]==1)
                {
                    q.add(new Pair(nrow,ncol,time+1));
                    visited[nrow][ncol]=2;
                    count++;

                }

            }
        }
        if(count!=cntFresh){
            return -1;
        }
        return Mintime;

    }

    public static void main(String[] args)
    {
        int n=3;
        int m=3;
        int mat[][]=new int[n][m];
        mat[0][0]=0;
        mat[0][1]=1;
        mat[0][2]=2;
        mat[1][0]=0;
        mat[1][1]=1;
        mat[1][2]=1;
        mat[2][0]=2;
        mat[2][1]=1;
        mat[2][2]=1;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(mat[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("The time taken to rot all organes is: "+rotOranges(mat));

    }
}
