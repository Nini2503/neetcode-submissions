class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
       Map<String,PriorityQueue<String>> hmap=new HashMap();
       List<String> res=new ArrayList<>();
       for(List<String> ticket:tickets)
        {
            if(!hmap.containsKey(ticket.get(0)))
            {
                hmap.put(ticket.get(0),new PriorityQueue<>());
            }
            hmap.get(ticket.get(0)).add(ticket.get(1));
        }
        visit("JFK",res,hmap);
        Collections.reverse(res);
        return res;
    }
    void visit(String src,List<String> res,Map<String,PriorityQueue<String>> hmap)
    {
        while(hmap.containsKey(src)&&hmap.get(src).size()>0)
        {
            visit(hmap.get(src).poll(),res,hmap);
        }
        res.add(src);
    }
}
