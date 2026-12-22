// Given a 2D array mat[][]. Find the minimum possible path cost from the top-left cell (0, 0) to the bottom-right cell by moving up, down, left, or right between adjacent cells.
//
//Note: The cost of a path is defined as the maximum absolute difference between the values of any two consecutive cells along that path.

package Graphs;

import java.util.PriorityQueue;

class Triple{
    int distance;
    int row;
    int col;
    Triple(int distance,int row, int col)
    {
        this.distance=distance;
        this.row = row;
        this.col = col;
    }
}
public class PathWithMinimumEffort
{
    public static int minCostPath(int[][] mat)
    {
        PriorityQueue<Triple> pq = new PriorityQueue<Triple>((x,y)->x.distance-y.distance);
        int n=mat.length;
        int m=mat[0].length;
        int dist[][]=new int[n][m];

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                dist[i][j]=Integer.MAX_VALUE;
            }
        }
        dist[0][0]=0;
        pq.add(new Triple(0,0,0));
        int dr[]={-1,0,1,0};
        int dc[]={0,1,0,-1};

        while(!pq.isEmpty())
        {
            Triple t=pq.poll();
            int diff=t.distance;
            int row=t.row;
            int col=t.col;

            if(row==n-1 && col==m-1){
                return diff;
            }

            for(int i=0;i<4;i++){
                int newr=row+dr[i];
                int newc=col+dc[i];

                if(newr>=0&&newr<n&&newc>=0&&newc<m){
                    int newEffort=Math.max(Math.abs(mat[row][col]-mat[newr][newc]),diff);

                    if(newEffort<dist[newr][newc]){
                        dist[newr][newc]=newEffort;
                        pq.add(new Triple(newEffort,newr,newc));
                    }
                }
            }
        }
        return 0;


    }


    public static void main(String[] args)
    {
        int[][] mat={{1,2,2},{3,8,2},{5,3,5}};

        System.out.println(minCostPath(mat));

        int[][] mat2={{7, 2, 6, 5},{3, 1, 10, 8}};
        System.out.println(minCostPath(mat2));


    }
}
