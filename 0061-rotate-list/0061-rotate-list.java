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
    public int cn(ListNode head){
        ListNode t = head;
        int a = 0;
        while(t!=null){
            a++;
            t = t.next;
        }
        return a;
    }
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null || head.next==null) return head;
        int x = cn(head);
        int r = k%x;
        
        while(r!=0){
            ListNode temp = head;
            ListNode p = null;
            while(temp.next!=null){
                p = temp;
                temp = temp.next;
            }
            temp.next = head;
            head = temp;

            // Previous last node becomes the tail
            p.next = null;
            
            r--;


           
        }
        return head;


        
    }
}