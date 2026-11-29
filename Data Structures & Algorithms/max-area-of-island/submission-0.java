class Solution {
    final int[][] DIR=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public int maxAreaOfIsland(int[][] grid) {
        int maxArea=0;
        for(int i=0;i<grid.length;i++)
        {
            for(int j=0;j<grid[0].length;j++)
            {
                if(grid[i][j]==1)
                {
                    maxArea=Math.max(maxArea,getCurrentArea(grid,i,j));
                }
            }
        }
        return maxArea;
    }
    int getCurrentArea(int[][] grid,int i,int j)
    {
        Queue<int[]> q=new LinkedList<>();
        grid[i][j]=2;
        q.add(new int[]{i,j});
        int area=1;
        while(!q.isEmpty())
        {
            int[] val=q.remove();
            for(int k=0;k<4;k++)
            {
                int X=val[0]+DIR[k][0];
                int Y=val[1]+DIR[k][1];
                if(X>=0 && Y>=0 && X<grid.length && Y<grid[X].length && grid[X][Y]==1)
                {
                    grid[X][Y]=2;
                    q.add(new int[]{X,Y});
                    area++;
                }
            }
            
        }
        return area;
    }
}
