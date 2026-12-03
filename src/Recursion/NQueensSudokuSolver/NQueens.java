package Recursion.NQueensSudokuSolver;

import java.util.ArrayList;

public class NQueens
{
    public static void position(int row, int n, int[]board, ArrayList<ArrayList<Integer>>ans)
    {
        //base case:All queens are placed
        if(row==n){
            ArrayList<Integer>temp=new ArrayList<>();

            for(int col:board){
                temp.add(col+1);
            }
            ans.add(temp);
            return;
        }
        for(int col=0;col<n;col++){
            if(isSafe(row,col,board)){
                //Place queen
                board[row]=col;
                //Move to next row
                position(row+1,n,board,ans);
                //Backtrack
                board[row]=-1;
            }
        }

    }
    public static boolean isSafe(int row,int col,int[] board)
    {
        //check previously placed queens
        for(int prevRow=0;prevRow<row;prevRow++){
            int prevCol=board[prevRow];
            //same column
            if(prevCol==col){
                return false;
            }
            //Same diagonal
            if(Math.abs(prevRow-row)==Math.abs(prevCol-col)){
                return false;
            }
        }
        return true;
    }
    public static ArrayList<ArrayList<Integer>>nQueen(int n){
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        int[]board=new int[n];
        for(int i=0;i<n;i++){
            board[i]=-1;
        }
        position(0,n,board,ans);

        return ans;
    }


    public static void main(String[] args)
    {
        ArrayList<ArrayList<Integer>> ans=nQueen(4);
        System.out.println(ans);


    }
}
