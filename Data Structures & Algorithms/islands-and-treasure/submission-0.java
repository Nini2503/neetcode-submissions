class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m=grid.length;
        int n=grid[0].length;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(grid[i][j]==0)
                    q.add(new int[]{i,j});
            }
        }
        int[][] DIR=new int[][]{{0,1},{1,0},{-1,0},{0,-1}};
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            for(int k=0;k<4;k++)
            {
                int X=curr[0]+DIR[k][0];
                int Y=curr[1]+DIR[k][1];

                if(X>=0 && Y>=0 && X<m && Y<n && grid[X][Y]==Integer.MAX_VALUE)
                {
                    q.add(new int[]{X,Y});
                    grid[X][Y]=grid[curr[0]][curr[1]]+1;
                }
            }
        }
    }
}
