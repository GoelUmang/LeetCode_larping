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
    Map<Node, Node> clone = new HashMap<>();

    // pass 1: make every node exist before I try to point at it
    for (Node cur = head; cur != null; cur = cur.next) {
        clone.put(cur, new Node(cur.val));
    }
    // pass 2: now every lookup is guaranteed to resolve
    for (Node cur = head; cur != null; cur = cur.next) {
        clone.get(cur).next = clone.get(cur.next);     // get(null) -> null, fine
        clone.get(cur).random = clone.get(cur.random);
    }
    return clone.get(head);
}
}