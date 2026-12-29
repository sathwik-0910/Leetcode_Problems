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
    public ListNode deleteDuplicates(ListNode head) {
        ListNode temp = head;
        ListNode nxt = null;
        if(head==null) return head;
        if(head.next!=null){
            nxt=head.next;
        }

        while(nxt!=null){
            if(temp.val==nxt.val){
                temp.next = nxt.next;
                nxt = nxt.next;

            }else{
                temp=temp.next;
                nxt=nxt.next;
            }    
        }
        return head;
    }
}