class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();

        int n=edges.length;
        for(int i=0;i<=n;i++)
            adj.add(new ArrayList<>());
            
        for(int[] edge:edges)
        {   
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);

            boolean[] visited=new boolean[n+1];
            boolean cycleDetected=dfs(adj,visited,edge[0],-1);
            if(cycleDetected)
                return edge;
        }
        return new int[0];
    }
    boolean dfs(List<List<Integer>> adj,boolean[] visited, int node,int parent)
    {
        if(visited[node])
            return true;

        visited[node]=true;
        for(int nei:adj.get(node))
        {
            if(nei==parent)
                continue;
            if(dfs(adj,visited,nei,node))
                return true;
        }
        return false;
    }
}
