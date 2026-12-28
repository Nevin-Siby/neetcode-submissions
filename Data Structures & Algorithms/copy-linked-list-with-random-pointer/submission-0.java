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
        Node temp = head;
        Node dummy = new Node(-1);
        Node curr = dummy;
        HashMap<Node, Node> hm = new HashMap<>();
        while(temp!=null){
            Node copy = new Node(temp.val);
            hm.put(temp, copy);

            curr.next = copy;
            curr = curr.next;
            temp = temp.next;
        }

        temp = head;
        curr = dummy.next;
        while(temp!=null){
            curr.random = hm.get(temp.random);
            curr = curr.next;
            temp = temp.next;
            
        }

        return dummy.next;
    }
}
