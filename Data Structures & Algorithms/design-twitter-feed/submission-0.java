class Twitter {
Map<Integer,Set<Integer>> followMap = new HashMap<>();  
    Map<Integer,List<int[]>> tweetMap=new HashMap<>();
    int timestamp=0;
    public Twitter() {
    }
    
    public void postTweet(int userId, int tweetId) {
        if(!tweetMap.containsKey(userId))
            tweetMap.put(userId,new ArrayList<>());
        tweetMap.get(userId).add(new int[]{tweetId,timestamp++});   
    }
    
    public List<Integer> getNewsFeed(int userId) {
        List<Integer> tweets=new ArrayList<>();
        PriorityQueue<int[]> pq=new PriorityQueue<>((a,b)->b[1]-a[1]);
        if(tweetMap.containsKey(userId))
            pq.addAll(tweetMap.get(userId));

        if(followMap.containsKey(userId))
        {
            Set<Integer> followers=followMap.get(userId);
            for(Integer follower:followers)
            {
                if(tweetMap.containsKey(follower))
                    pq.addAll(tweetMap.get(follower));
            }    

        }
        for(int i=0;i<10;i++)
        {
            if(pq.peek()!=null)
                tweets.add(pq.poll()[0]);
        }
        return tweets;
    }
    
    public void follow(int followerId, int followeeId) {
         if(!followMap.containsKey(followerId))
            followMap.put(followerId,new HashSet<>());
        followMap.get(followerId).add(followeeId); 
    }
    
    public void unfollow(int followerId, int followeeId) {
        if(followMap.containsKey(followerId))
            followMap.get(followerId).remove(followeeId); 
    }
}
