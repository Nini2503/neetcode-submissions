class Solution {
    final static int[][] DIR={{0,1},{1,0},{-1,0},{0,-1}};
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        List<List<Integer>> res=new ArrayList<>();

        Queue<int[]> pacificQ=new LinkedList<>();
        Queue<int[]> atlanticQ=new LinkedList<>();
        int m=heights.length;
        int n=heights[0].length;
        for(int i=0;i<m;i++)
        {
            pacificQ.add(new int[]{i,0});
            atlanticQ.add(new int[]{i,n-1});
        }
        for(int i=0;i<n;i++)
        {
            pacificQ.add(new int[]{0,i});
            atlanticQ.add(new int[]{m-1,i});
        }
        boolean[][] pacific=bfs(pacificQ,heights);
        boolean[][] atlantic=bfs(atlanticQ,heights);

        for(int i=0;i<heights.length;i++)
            for(int j=0;j<heights[i].length;j++)
                {
                    if(pacific[i][j]&&atlantic[i][j])
                        res.add(List.of(i,j));
                }
        
        return res;
    }
    boolean[][] bfs(Queue<int[]> q,int[][] heights)
    {
        int m=heights.length;
        int n=heights[0].length;
        boolean[][]  res=new boolean[m][n];
        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            res[curr[0]][curr[1]]=true;
            for(int k=0;k<4;k++)
            {
                int X=curr[0]+DIR[k][0];
                int Y=curr[1]+DIR[k][1];

                if(X<0||Y<0||X>=m||Y>=n)
                    continue;
                
                if(res[X][Y])
                    continue;

                if(heights[X][Y]< heights[curr[0]][curr[1]])
                    continue;
                    
                q.offer(new int[]{X,Y});

            }
        }
        return res;
    }

}
