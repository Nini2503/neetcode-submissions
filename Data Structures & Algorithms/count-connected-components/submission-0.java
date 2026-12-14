class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();

        for(int i=0;i<n;i++)
            adj.add(new ArrayList<>());

        for(int[] edge:edges)
        {
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        HashSet<Integer> visited=new HashSet<>();
        int count=0;
        for(int i=0;i<n;i++)
        {
            if(!visited.contains(i))
            {
                dfs(i,visited,adj);
                count++;
            }
        }
        return count;
    }
    void dfs(int i,HashSet<Integer> visited,List<List<Integer>> adj)
    {
        if(visited.contains(i))
            return;
        visited.add(i);
        for(int nei:adj.get(i))
        {
            if(nei==i)
                continue;
            dfs(nei,visited,adj);
        }
    }
}
