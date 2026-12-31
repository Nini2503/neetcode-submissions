class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    public MedianFinder() {
        minHeap=new PriorityQueue<>((a,b)->b-a);
        maxHeap=new PriorityQueue<>((a,b)->a-b);
    }
    
    public void addNum(int num) {
        minHeap.add(num);
        maxHeap.add(minHeap.poll());
        if(minHeap.size()<maxHeap.size())
            minHeap.add(maxHeap.poll());
        //System.out.println(minHeap);
    }
    
    public double findMedian() {
        int maxHeapSize=maxHeap.size();
        int minHeapSize=minHeap.size();
        //System.out.println(minHeapSize +" ** "+maxHeapSize);
        if(maxHeapSize==minHeapSize)
            return ((double)maxHeap.peek()+minHeap.peek())/2;
        else if(minHeapSize>maxHeapSize)
            return minHeap.peek();
        else 
            return maxHeap.peek(); 
    }
}
