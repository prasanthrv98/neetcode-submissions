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
        if(node == null) return null;

        Map<Node, Node> copies = new HashMap<>();
        Queue<Node> queue = new ArrayDeque<>();

        queue.offer(node);
        copies.put(node, new Node(node.val));

        while(!queue.isEmpty()){
            Node current = queue.poll();

            for(Node neighbor: current.neighbors){
                if(!copies.containsKey(neighbor)){
                    
                    copies.put(neighbor, new Node(neighbor.val));
                    queue.offer(neighbor);
                }

                Node currentCopy = copies.get(current);
                Node neighborCopy = copies.get(neighbor);

                currentCopy.neighbors.add(neighborCopy);
            }
        }

        return copies.get(node);
    }
}