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
    public ListNode removeNodes(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        while(head != null){
            list.add(head.val);
            head = head.next;
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int max = Integer.MIN_VALUE;
        for(int i=list.size()-1;i>=0;i--){
            if(list.get(i)>=max){
                ans.add(list.get(i));
                max = list.get(i);
            }
        }
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for(int i=ans.size()-1;i>=0;i--){
            tail.next = new ListNode(ans.get(i));
            tail = tail.next;
        }
        return dummy.next;
    }
}