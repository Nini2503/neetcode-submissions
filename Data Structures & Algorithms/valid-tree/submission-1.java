class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length>n-1)
            return false;

        List<Integer>[] adj=new ArrayList[n];
        for(int i=0;i<n;i++)
            adj[i]=new ArrayList<>();

        for(int[] edge:edges)
        {
            adj[edge[0]].add(edge[1]);
            adj[edge[1]].add(edge[0]);
        }

        HashSet<Integer> visited=new HashSet<>();
        if(!dfs(0,-1,visited,adj))
            return false;
        return visited.size()==n;

    }
    boolean dfs(int node, int parent,HashSet<Integer> visited,List<Integer>[] adj)
    {
        if(visited.contains(node))
            return false;

        visited.add(node);
        for(int nei:adj[node])
        {
            if(nei==parent)
                continue;
            if(!dfs(nei,node,visited,adj))
                return false;
        }
        return true;
    }

}
