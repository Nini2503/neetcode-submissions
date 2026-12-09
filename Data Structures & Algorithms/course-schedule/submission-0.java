class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        int[] indegree=new int[numCourses];
        List<Integer>[] adj=new ArrayList[numCourses];
        for(int i=0;i<numCourses;i++)
            adj[i]=new ArrayList<>();

        for(int[] pre:prerequisites)
        {
            adj[pre[1]].add(pre[0]);
            indegree[pre[0]]++;
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
                q.add(i);
        }
        int finish=0;
        while(!q.isEmpty())
        {
            int course=q.poll();
            finish++;
            for(int c:adj[course])
            {
                indegree[c]--;
                if(indegree[c]==0)
                    q.offer(c);
            }
        }
        return finish==numCourses;
    }
}
