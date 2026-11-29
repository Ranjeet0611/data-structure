/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
}
*/

class Solution {
    public Node cloneGraph(Node node) {
        if(node==null){
            return null;
        }
        Map<Node,Node> map = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(node);
        map.put(node,new Node(node.val,new ArrayList<>()));
        while(!queue.isEmpty()){
            Node h = queue.poll();
            for(Node neigbor:h.neighbors){
                if(!map.containsKey(neigbor)){
                    map.put(neigbor,new Node(neigbor.val,new ArrayList<>()));
                    queue.add(neigbor);
                }
                map.get(h).neighbors.add(map.get(neigbor));
            }
        }
        return map.get(node);
    }
}