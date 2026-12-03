package Recursion.NQueensSudokuSolver;

public class SudokuSolver
{
    public static boolean isSafe(int[][]mat,int row,int col,int num){
        //1. CheckRow
        for(int j=0;j<9;j++){
            if(mat[row][j]==num){
                return false;
            }
        }
        //2. Check Column
        for(int i=0;i<9;i++){
            if(mat[i][col]==num){
                return false;
            }
        }
        //3. Check 3*3 subgrid
        int startRow=(row/3)*3;
        int startCol=(col/3)*3;

        for(int i=startRow;i<startRow+3;i++){
            for(int j=startCol;j<startCol+3;j++){

                if(mat[i][j]==num){
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean solveSudoku(int[][] mat)
    {
        //Traverse the entire board
        for(int row=0;row<9;row++){
            for(int col=0;col<9;col++){
                //find an empty cell
                if(mat[row][col]==0){
                    //Try numbers from 1 to 9
                    for(int num=1;num<=9;num++){

                        if(isSafe(mat,row,col,num)){
                            //Choose
                            mat[row][col]=num;
                            //Explore
                            if(solveSudoku(mat)){
                                return true;
                            }
                            //Undo (backTrack)
                            mat[row][col]=0;
                        }
                    }
                    //No number worked
                    return false;
                }
            }
        }
        return true;
    }


    public static void main(String[] args)
    {
        int mat[][]={{5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},

                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},

                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}};

        if(solveSudoku(mat)) {
            System.out.println("Sudoku Solved");

            for (int i = 0; i < 9; i++) {
                for (int j = 0; j < 9; j++) {
                    System.out.print(mat[i][j] + " ");
                }
                System.out.println();
            }
        }
        else{
            System.out.println("No solution exists");
        }
    }
}