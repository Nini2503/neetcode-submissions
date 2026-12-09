class Solution {
    static final int[][] DIR={{0,1},{1,0},{-1,0},{0,-1}};
    int m;
    int n;
    public void solve(char[][] board) {
        m=board.length;
        n=board[0].length;
        Queue<int[]> q=new LinkedList<>();
        for(int i=0;i<m;i++)
        {
            if(board[i][0]=='O')
            {
                board[i][0]='#';
                q.offer(new int[]{i,0});
            }
            if(board[i][n-1]=='O')
            {
                board[i][n-1]='#';
                q.offer(new int[]{i,n-1});
            }
        }

        for(int i=0;i<n;i++)
        {
            if(board[0][i]=='O')
            {
                board[0][i]='#';
                q.offer(new int[]{0,i});
            }
            if(board[m-1][i]=='O')
            {
                board[m-1][i]='#';
                q.offer(new int[]{m-1,i});
            }
        }

        while(!q.isEmpty())
        {
            int[] curr=q.poll();
            for(int k=0;k<4;k++)
            {
                int X=curr[0]+DIR[k][0];
                int Y=curr[1]+DIR[k][1];
                if(X>0 && Y>0 && X<m-1 && Y<n-1 && board[X][Y]=='O')
                {
                    board[X][Y]='#';
                    q.offer(new int[]{X,Y});
                }
            }
        }
        for(int i=0;i<m;i++)
        {
            for(int j=0;j<n;j++)
            {
                if(board[i][j]=='#')
                    board[i][j]='O';
                else if(board[i][j]=='O')
                    board[i][j]='X';
            }
        }
    }
    
}
