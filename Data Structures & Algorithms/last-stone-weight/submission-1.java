class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> q=new PriorityQueue<>((a,b)->b-a);
        for(int stone:stones)
            q.offer(stone);
            int count=q.size();  
            int ans=stones[0];
        while(count>1)
        {
            int a=q.poll();
            int b=q.poll();
            ans=Math.abs(a-b);
            q.offer(ans);
            count=q.size();
        }
        return ans;
    }
}
