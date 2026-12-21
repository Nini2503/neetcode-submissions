class KthLargest {
    PriorityQueue<Integer> minQ;
    int k;
    public KthLargest(int k, int[] nums) {
        minQ=new PriorityQueue<Integer>();
        this.k=k;
        for(int num:nums)
        {
            add(num);
        }
    }
    
    public int add(int val) {
        if(minQ.size()>=k)
        {
            if(val>minQ.peek())
            {
                minQ.poll();
                 minQ.add(val);
            }
        }
        else
            minQ.add(val);
        return minQ.peek();
    }
}
