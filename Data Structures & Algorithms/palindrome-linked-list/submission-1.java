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
    public boolean isPalindrome(ListNode head) {

        Stack<Integer> s = new Stack<>();
        ListNode temp = head;

        while(head != null){
            s.push(head.val);
            head = head.next;
        }

        while(temp != null && temp.val == s.pop()){
            temp = temp.next;
        }

        return temp == null;
        
    }
}