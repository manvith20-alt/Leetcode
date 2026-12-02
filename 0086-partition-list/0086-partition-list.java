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
    public ListNode partition(ListNode head, int x) {

        if(head == null || head.next == null){
            return head;
        }
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<Integer> greater = new ArrayList<>();

        ListNode curr = head;

        while(curr != null){
            if(curr.val < x){
                list.add(curr.val);
            }
            else{
                greater.add(curr.val);
            }
            curr = curr.next;
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for(int i = 0; i < list.size(); i++){
            tail.next = new ListNode(list.get(i));
            tail = tail.next;
        }
        for(int i = 0; i < greater.size(); i++){
            tail.next = new ListNode(greater.get(i));
            tail = tail.next;
        }
        return dummy.next;
    }
}
