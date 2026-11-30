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
    public void reorderList(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();
        ListNode curr = head;

        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
        }
        curr = head;
        int l = 0;
        int r = list.size()-1;
        while(l<r){
            curr.val = list.get(l);
            curr = curr.next;
            curr.val = list.get(r);
            curr = curr.next;
            l++;
            r--;
        }
        if(list.size()%2==1){
            curr.val = list.get(l);
        }
        
    }
}