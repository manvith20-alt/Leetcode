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
    public int[] nextLargerNodes(ListNode head) {
        ArrayList<Integer> list = new ArrayList<>();

        ListNode dummy = head;
        while(dummy != null){
            list.add(dummy.val);
            dummy = dummy.next;
        }
        int[] ans = new int[list.size()];
        for(int i=0;i<list.size();i++){
            if(i<list.size()-1){
                int j = i+1;
                while(j < list.size() && list.get(j) <= list.get(i)){
                    j++;
                }
                if(j < list.size()){
                    ans[i]=list.get(j);
                }
                else{
                    ans[i]=0;
                }

            }
            else{
                ans[i]=0;
            }
        }
        return ans;
    }
}