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
        
        ListNode temp1 = reverseList(head);
        ListNode skipedNode = removeNode(temp1, n);
        ListNode temp2 = reverseList(skipedNode);
        return temp2;
    }

    private ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while(curr!=null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    private ListNode removeNode(ListNode head, int n) {
        int count = 1;
        if(head==null) {
            return null;
        }
        if(n==1) {
            return head.next;
        }
        ListNode current = head;
        while(current.next!=null){
            if(count == n-1) {
                current.next = current.next.next;
                break;
            }
            current = current.next;
            count++;
        }
        return head;
    }
}
