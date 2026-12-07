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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count = 0;
        ListNode t= head;
        while (t!=null){
            count++;
            t = t.next;
        }
        int pos = count-n;
        ListNode temp = head;
        if(head.next == null && n == 1){
            head = head.next;
            return head;
        }
        if(count == n){
            head = head.next;
        }
        for(int i=0; i<pos-1 && temp !=  null;i++){
            temp=temp.next;
        }
        if(temp.next!= null && temp.next.next!= null){
            temp.next=temp.next.next;
        }
        else 
            temp.next = null;

        return head;
        
    }
}