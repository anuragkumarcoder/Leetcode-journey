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
     ListNode dummy=new ListNode(-1);
     void helper(ListNode newNode){
        ListNode temp=dummy.next;
        if(dummy.next==null){
            dummy.next=newNode;
            return;
        }
        if(temp.val>=newNode.val){
            dummy.next=newNode;
            newNode.next=temp;
            return;
        }
        while( temp.next!=null && temp.next.val<newNode.val ){
            temp=temp.next;

        }
        ListNode forward=temp.next;
        temp.next=newNode;
        if(forward!=null){
            newNode.next=forward;
        }
        return;

     }
    public ListNode insertionSortList(ListNode head) {
        
       
       
        while(head!=null){
            helper(new ListNode(head.val));
            head=head.next;
        }
        return dummy.next;

    }
}