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
    public ListNode insertGreatestCommonDivisors(ListNode head) {
        if(head.next == null) return head;
        ListNode n = head;
        ListNode nn = head.next;
        while(nn != null){
            int g = GCD(n.val, nn.val);
            ListNode gn = new ListNode(g);
            n.next = gn;
            gn.next = nn;
            n = nn;
            nn = nn.next;
        }
        return head;
    }
    int GCD(int a, int b){
        while(b != 0){
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}