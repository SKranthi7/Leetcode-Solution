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
        if(head==null){
            return null;
        }
        
        ListNode temp=head;
        int n=0;
        while(temp!=null){
            temp=temp.next;
            n++;
        }
        k=k%n;
        if(k==0){
            return head;
        }
        ListNode t=head;
        for(int i=0;i<n-k-1;i++){
            t=t.next;
        }
        ListNode tail=t.next;
        ListNode tt=tail;
        t.next=null;
        while(tt.next!=null){
            tt=tt.next;
        }
        tt.next=head;
        return tail;
    }
}