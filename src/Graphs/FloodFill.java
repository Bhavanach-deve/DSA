//Given a 2D grid image[][], where each image[i][j] represents the color of a pixel in the image. Also provided a coordinate (sr, sc) representing the starting pixel (row and column) and a new color value newColor.
package Graphs;

public class FloodFill
{
    public static int[][]floodFill(int[][] image,int sr,int sc,int newColor)
    {
        int initialColor=image[sr][sc];
        int[][]ans=image;
        int delRow[]={-1,0,+1,0};
        int delCol[]={0,+1,0,-1};

        dfs(sr,sc,ans,image,newColor,delRow,delCol,initialColor);

        return ans;

    }
    public static void dfs(int row,int col,int[][]ans,int[][] image,int newColor,int delRow[],int delCol[],int initialColor)
    {
        ans[row][col]=newColor;
        int n=image.length;
        int m=image[0].length;
        for(int i=0;i<4;i++){
            int nrow=row+delRow[i];
            int ncol=col+delCol[i];

            if(nrow>=0 && nrow<n && ncol>=0 && ncol<m && image[nrow][ncol]==initialColor && ans[nrow][ncol]!=newColor){
                dfs(nrow,ncol,ans,image,newColor,delRow,delCol,initialColor);
            }
        }
    }

    public static void main(String[] args)
    {
        int[][]image=new int[3][4];
        int sr=1;
        int sc=2;
        int newColor=3;
        image[0][0]=0;
        image[0][1]=1;
        image[0][2]=1;
        image[0][3]=0;
        image[1][0]=0;
        image[1][1]=1;
        image[1][2]=1;
        image[1][3]=1;
        image[2][0]=1;
        image[2][1]=0;
        image[2][2]=1;
        image[2][3]=1;

        for(int row=0;row<3;row++){
            for(int col=0;col<4;col++){
                System.out.print(image[row][col]+" ");
            }
            System.out.println();
        }

        System.out.println("The new floodFill matrix: ");

        floodFill(image,sr,sc,newColor);


        for(int row=0;row<3;row++){
            for(int col=0;col<4;col++){
                System.out.print(image[row][col]+" ");
            }
            System.out.println();
        }

    }
}
