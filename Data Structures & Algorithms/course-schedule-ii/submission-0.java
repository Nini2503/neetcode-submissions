class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] indegree=new int[numCourses];
        List<Integer>[] adj=new ArrayList[numCourses];

        for(int i=0;i<numCourses;i++)
            adj[i]=new ArrayList<>();
        
        for(int[] pre:prerequisites)
        {
            indegree[pre[0]]++;
            adj[pre[1]].add(pre[0]);
        }

        Queue<Integer> q=new LinkedList<>();
        for(int i=0;i<numCourses;i++)
        {
            if(indegree[i]==0)
                q.offer(i);
        }

        List<Integer> res=new ArrayList<>();
        while(!q.isEmpty())
        {
            int course=q.poll();
            res.add(course);

            for(int c:adj[course])
            {
                indegree[c]--;
                if(indegree[c]==0)
                    q.offer(c);
            }
        }
        if(res.size()==numCourses)
        {
            int[] out=new int[numCourses];
            for(int i=0;i<numCourses;i++)
                out[i]=res.get(i);
            return out;
        }
        return new int[0];

    }
}
