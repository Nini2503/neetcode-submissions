class Solution {
    int[][] DIR=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
    public int numIslands(char[][] grid) {
       int count=0;
       int m=grid.length;
       int n=grid[0].length;
       for(int i=0;i<m;i++)
       {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]=='1')
                {
                    markIsland(grid,i,j);
                    count++;
                }
            }
       }
       return count; 
    }
    void markIsland(char[][] grid,int i,int j)
    {
        Queue<int[]> q=new LinkedList<>();
        q.add(new int[]{i,j});

        grid[i][j]='2';
        while(!q.isEmpty())
        {
            int[] val=q.remove();
            for(int k=0;k<4;k++)
            {
                int X=val[0]+DIR[k][0];
                int Y=val[1]+DIR[k][1];
                if(X>=0 && Y>=0 && X<grid.length && Y<grid[X].length && grid[X][Y]=='1')
                {
                    grid[X][Y]='2';
                    q.add(new int[]{X,Y});
                }

            }
        }
    }
}
