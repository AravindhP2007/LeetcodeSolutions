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
    public boolean isPalindrome(ListNode head) {
        
        int top=-1;
        ListNode t= head;
        int count=0;
        while(t!=null){
            count++;
            t=t.next;
        }
        ListNode temp = head;
        int stack[] = new int[count];
        for(int i = 0; i < count/2; i++) {
            stack[++top] = temp.val;
            temp = temp.next;
        }
        if(count % 2 != 0) {
            temp = temp.next;
        }
        while(temp != null) {

            if(stack[top] != temp.val) {
                return false;
            }

            top--;
            temp = temp.next;
        }
        return true;
    }
}