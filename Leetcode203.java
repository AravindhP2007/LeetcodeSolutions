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
    public ListNode removeElements(ListNode head, int val) {
        if(head == null){
            return head;
        }
        while(head.val == val){
            if(head.next != null){
                head = head.next;
            }
            else{
                head = null;
                return head;
            }
        }
        ListNode temp = head;
        ListNode prev = temp;
        while(temp != null){
            if(temp.val != val){
                prev = temp;
                temp = temp.next;
            }
            else if(temp.val == val && prev.next.next != null){
                prev.next = prev.next.next;
                temp = temp.next;
            }
            else {
                prev.next = null;
                temp = temp.next;
            }
        }
        return head;
    }
}