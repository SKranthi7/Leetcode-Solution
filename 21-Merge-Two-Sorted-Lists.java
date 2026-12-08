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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode head=new ListNode(-1);
        ListNode d=head;

        while(list1!=null||list2!=null){
            if(list2==null||(list1!=null&&list1.val<=list2.val)){
                ListNode temp=new ListNode(list1.val);
                
                    head.next=temp;
                    head=head.next;
                
                list1=list1.next;
            }
            else{
                ListNode temp=new ListNode(list2.val);
                
                
                    head.next=temp;
                    head=head.next;
                
                list2=list2.next;
            }
        }
        return d.next;
    }
}