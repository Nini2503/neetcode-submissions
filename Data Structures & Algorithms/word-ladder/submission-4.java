class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        
        if(beginWord.length()!=endWord.length())
            return 0;
        
        wordList.add(beginWord);
        
        HashMap<String,List<String>>  nextWordMap= new HashMap<String,List<String>>();

        int n=wordList.size();
        for(int i=0;i<n;i++)
        {
            String word1=wordList.get(i);
            
            for(int j=i+1;j<n;j++)
            {
                String word2=wordList.get(j);
                if(word1.length()!=word2.length())
                    continue;
                if(isNextWord(word1,word2))
                {
                    if(nextWordMap.get(word1)==null)
                        nextWordMap.put(word1,new ArrayList<>());
                    nextWordMap.get(word1).add(word2);

                    if(nextWordMap.get(word2)==null)
                        nextWordMap.put(word2,new ArrayList<>());
                    nextWordMap.get(word2).add(word1);
                }
            }
        }
        Queue<String> q=new LinkedList<>();
        q.add(beginWord);
        HashSet<String> visited=new HashSet<>();
        visited.add(beginWord);
        int steps=1;
        while(!q.isEmpty())
        {
            
            steps++;
            int size=q.size();
            //System.out.println(steps);
            for(int i=0;i<size;i++)
            {
                String curr=q.poll();
                List<String> nextWords=nextWordMap.get(curr);
                if(nextWords!=null)
                for(String word:nextWords)
                {
                  // System.out.println(curr+" "+word+" "+endWord);
                    if(word.equals(endWord))
                        return steps;
                    if(!visited.contains(word))
                    {
                        q.add(word);
                        visited.add(word);
                    }
                }
            }

        }
        return 0;

    }
    boolean isNextWord(String word1,String word2)
    {
        int count=0;
        for(int i=0;i<word1.length();i++)
        {
            if(word1.charAt(i)!=word2.charAt(i))
                count++;
        }
        return count==1;
    }
}
