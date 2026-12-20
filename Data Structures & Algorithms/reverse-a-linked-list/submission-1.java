/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {

        ListNode t = head;
        ListNode p = null;

        while(t!=null){
            ListNode f = t.next;
            t.next = p;
            p = t;
            t = f;
        }
        return p;
    }
}
