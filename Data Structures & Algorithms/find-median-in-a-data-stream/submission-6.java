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
    }
    
    public double findMedian() {
        int maxHeapSize=maxHeap.size();
        int minHeapSize=minHeap.size();
        if(maxHeapSize==minHeapSize)
            return ((double)maxHeap.peek()+minHeap.peek())/2;
        return minHeap.peek(); 
    }
}
