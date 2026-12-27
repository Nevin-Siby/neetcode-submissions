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
    public void reorderList(ListNode head) {
        //divide into two half
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        //reverse second half
        ListNode temp = slow.next;
        ListNode prev = null;

        while(temp != null){
            ListNode front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        
        slow.next = null;
        ListNode temp1 = head;
        ListNode temp2 = prev;
        while(temp2!=null){
            ListNode temp3 = temp1.next;
            ListNode temp4 = temp2.next;
            temp1.next = temp2;
            temp2.next = temp3;
            
            temp1 = temp3; 
            temp2 = temp4;
        }
        
    }
}
