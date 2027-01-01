class TrieNode
{
    TrieNode[] children=new TrieNode[26];
    boolean isEnd=false;
}
class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root=new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr=root;
        for(char c:word.toCharArray())
        {
            int i=c-'a';
            if(curr.children[i]==null)
                curr.children[i]=new TrieNode();
            curr=curr.children[i];
        }
        curr.isEnd=true;
    }

    public boolean search(String word) {
        return dfs(word,root,0);
    }
    boolean dfs(String word,TrieNode curr,int index)
    {
        if(index==word.length())
            return curr.isEnd;
        char c=word.charAt(index);
        if(c=='.')
        {
            for(int i=0;i<26;i++)
            {
                if(curr.children[i]!=null)
                    if(dfs(word,curr.children[i],index+1))
                        return true;
            }
        }
        else
        {
            int k=c-'a';
            if(curr.children[k]==null)
                return false;
            curr=curr.children[k];
            return dfs(word,curr,index+1);
        }
        return false;
        
    }
}
