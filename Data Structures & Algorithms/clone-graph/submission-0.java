/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    public Node cloneGraph(Node node) {
     Map<Node,Node> oldToNew=new HashMap<>();
        Node newNode=dsf(oldToNew,node);
        return newNode;
        
    }
    Node dsf(Map<Node,Node> oldToNew,Node node)
    {
        if(node==null)
            return null;
        Node newN=new Node(node.val);
        newN.neighbors=new ArrayList<>();
        oldToNew.put(node,newN);
        for(Node neighbor:node.neighbors)
        {
            if(oldToNew.containsKey(neighbor))
            {
                newN.neighbors.add(oldToNew.get(neighbor));
            }
            else
            newN.neighbors.add(dsf(oldToNew,neighbor));
        }
        return newN;   
    }
}