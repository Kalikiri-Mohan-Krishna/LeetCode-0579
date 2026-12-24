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
    
    public ListNode reverseKGroup(ListNode head, int k) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> si = new Stack<>();
        ListNode dum = new ListNode(0);
        ListNode x = dum;
        ListNode temp = head;
        int f = 0;
        while(temp!=null){
            st.push(temp.val);
            f++;
            if(f==k){
                while(!st.isEmpty()){
                    x.next = new ListNode(st.pop());
                    x = x.next;
                }
                f= 0;
                
            }
            if(temp.next==null && f<k){
                while(!st.isEmpty()){
                    si.push(st.pop());
                }
                while(!si.isEmpty()){
                    x.next = new ListNode(si.pop());
                    x = x.next;

                }

            }
            temp = temp.next;

        }
        return dum.next;

       
    }
}