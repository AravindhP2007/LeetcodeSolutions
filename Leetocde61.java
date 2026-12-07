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
    public ListNode rotateRight(ListNode head, int k) {
        ListNode temp = head;
        int count=1;
        if( head == null)
            return head;
        while(temp.next!=null){
            count++;
            temp=temp.next;
        }
        temp.next = head;
        int pos = count-(k%count);
        ListNode t = head;
        for(int i=1;i<pos;i++){
            t = t.next;
        }
        ListNode h = t.next;
        t.next=null;
        return h;
    }
}