//Given a 2d matrix grid[][] of size n*m, consisting of 'W's (Water) and 'L's (Land). Find the number of islands.
package Graphs.NoOfConnectedComponents;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CountIslands
{
    public static int islands(ArrayList<String>grid){
        int n=grid.size();
        int m=grid.get(0).length();

        boolean[][] visited=new boolean[n][m];
        //All 8 directions
        int[]delRow={-1,-1,-1,0,0,1,1,1};
        int[]delCol={-1,0,1,-1,1,-1,0,1};

        int count=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid.get(i).charAt(j)=='L'&&!visited[i][j]){
                    count++;

                    Queue<int[]> q=new LinkedList<>();
                    q.add(new int[]{i,j});
                    visited[i][j]=true;
                    while(!q.isEmpty()){
                        int[] cell=q.poll();

                        int row=cell[0];
                        int col=cell[1];

                        for(int k=0;k<8;k++){
                            int newRow=row+delRow[k];
                            int newCol=col+delCol[k];

                            if(newRow>=0 && newRow<n && newCol>=0 && newCol<m){
                                if(grid.get(newRow).charAt(newCol)=='L'&&!visited[newRow][newCol]){
                                    visited[newRow][newCol]=true;

                                    q.add(new int[]{newRow,newCol});
                                }
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args)
    {
        ArrayList<String>grid=new ArrayList<>();
        grid.add("LLWWW");
        grid.add("WLWWL");
        grid.add("LWWLL");
        grid.add("WWWWW");
        grid.add("LWWLW");

        System.out.println("There are "+islands(grid)+" islands");
    }
}
