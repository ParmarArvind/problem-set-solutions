class Solution {
    private int solve(int [][]grid)
    {
        int row=grid.length;
        int col=grid[0].length;

        int totalNoOfPyramid=0;

        int [][]pyramidGrid=new int[row][];

        for(int i=0;i<row;i++)
        {
            pyramidGrid[i]=grid[i].clone();
        }

        for(int i=1;i<row;i++)
        {
            for(int j=1;j<col-1;j++)
            {
                if(pyramidGrid[i][j]==1 && pyramidGrid[i-1][j]>=1)
                {
                    pyramidGrid[i][j]=Math.min(pyramidGrid[i-1][j-1] ,pyramidGrid[i-1][j+1])+1;
                    int height =pyramidGrid[i][j];
                    totalNoOfPyramid += height-1;
                }
            }
        }

        return totalNoOfPyramid;
    }
    public int countPyramids(int[][] grid) {
      int result=solve(grid);
      int row=grid.length;

      int [][]rev= new int[row][];  
      for(int i=0;i<row;i++)
      {
        rev[i]=grid[row-i-1];
      }

      result+=solve(rev);

      return result;
    }
}