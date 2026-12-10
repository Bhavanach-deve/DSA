
package Graphs;

public class SurroundedRegions {

    public static void fill(char[][] grid) {

        int n = grid.length;
        int m = grid[0].length;

        filling(n, m, grid);
    }

    public static void dfs(
            int row, int col,
            int vis[][],
            char[][] mat,
            int delRow[],
            int delCol[]) {

        vis[row][col] = 1;

        int n = mat.length;
        int m = mat[0].length;

        for (int i = 0; i < 4; i++) {

            int nrow = row + delRow[i];
            int ncol = col + delCol[i];

            if (nrow >= 0 && nrow < n &&
                    ncol >= 0 && ncol < m &&
                    vis[nrow][ncol] == 0 &&
                    mat[nrow][ncol] == 'O') {

                dfs(nrow, ncol, vis, mat, delRow, delCol);
            }
        }
    }

    public static char[][] filling(int n, int m, char[][] mat) {

        int delRow[] = {-1, 0, 1, 0};
        int delCol[] = {0, 1, 0, -1};

        int vis[][] = new int[n][m];

        // Traverse first row and last row
        for (int j = 0; j < m; j++) {

            // First row
            if (vis[0][j] == 0 && mat[0][j] == 'O') {
                dfs(0, j, vis, mat, delRow, delCol);
            }

            // Last row
            if (vis[n-1][j] == 0 && mat[n-1][j] == 'O') {
                dfs(n-1, j, vis, mat, delRow, delCol);
            }
        }

        // Traverse first column and last column
        for (int i = 0; i < n; i++) {

            // First column
            if (vis[i][0] == 0 && mat[i][0] == 'O') {
                dfs(i, 0, vis, mat, delRow, delCol);
            }

            // Last column
            if (vis[i][m-1] == 0 && mat[i][m-1] == 'O') {
                dfs(i, m-1, vis, mat, delRow, delCol);
            }
        }

        // Convert surrounded O into X
        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (vis[i][j] == 0 && mat[i][j] == 'O') {
                    mat[i][j] = 'X';
                }
            }
        }

        return mat;
    }

    public static void main(String[] args) {

        char[][] grid = {
                {'X','X','X','X','X'},
                {'X','O','O','X','O'},
                {'X','X','O','X','O'},
                {'X','O','X','O','X'},
                {'O','O','X','X','X'}
        };

        System.out.println("Original Grid:");

        printGrid(grid);

        fill(grid);

        System.out.println("The surrounded regions are:");

        printGrid(grid);
    }

    public static void printGrid(char[][] grid) {

        for (int i = 0; i < grid.length; i++) {

            for (int j = 0; j < grid[0].length; j++) {

                System.out.print(grid[i][j] + " ");
            }

            System.out.println();
        }
    }
}
