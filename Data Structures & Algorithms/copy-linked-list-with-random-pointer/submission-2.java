/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {

        Map<Node, Node> store = new HashMap<>();

        Node first = head;
        Node second = head;

        while(first!=null) {
            store.put(first, new Node(first.val));
            first = first.next;
        }

        while(second!=null) {
            Node nodeCreated = store.get(second);
            nodeCreated.next = store.get(second.next);
            nodeCreated.random = store.get(second.random);
            second = second.next;
        }

        return store.get(head);
        
    }
}
