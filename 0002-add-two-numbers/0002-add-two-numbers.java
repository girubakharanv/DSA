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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode ans=new ListNode();
        ListNode cur=ans;
        int sum;
        int c=0;
        while(l1!=null||l2!=null||c!=0){
            sum=c;
            if(l1!=null){
                sum+=l1.val;
                l1=l1.next;
            }
             if(l2!=null){
                sum=sum+l2.val;
                l2=l2.next;
            }
            c=sum/10;
            int digit=sum%10;
            ans.val=digit;
            if(l1!=null||l2!=null||c!=0){
            ans.next=new ListNode();
            ans=ans.next;
            }
           
        }
        return cur;
    }
}