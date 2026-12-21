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
    public int getDecimalValue(ListNode head) {
        StringBuilder sb = new StringBuilder("");

        ListNode temp = head;
        while(temp!=null){
            sb.append(temp.val);
            temp=temp.next;
        }
        int ans = 0;
        int n = sb.length();
        int t=0;
        for(int i=n-1;i>=0;i--){
            if(sb.charAt(i)=='1') ans+=Math.pow(2,t);
            t++;
        }
        return ans;
    }
}