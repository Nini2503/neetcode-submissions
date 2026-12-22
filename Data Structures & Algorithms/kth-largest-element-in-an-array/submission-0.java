class Solution {
    public int findKthLargest(int[] nums, int k) {
        if(nums.length<k)
            throw new IllegalArgumentException();
        PriorityQueue<Integer> q=new PriorityQueue<>((a,b)->b-a);
        for(int num:nums)
            q.offer(num);
        for(int i=1;i<k;i++)
            q.poll();
        return q.poll();
    }
}
