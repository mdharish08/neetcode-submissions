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

    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b) -> Integer.compare(a.val, b.val));

        ListNode ans = null , prev = null;
        for(ListNode node : lists){
            if(node != null){
                 pq.offer(node);
            }
        }

        while(!pq.isEmpty()){
            ListNode cur = pq.poll();
            if(cur.next != null){
                pq.offer(cur.next);
            }
            cur.next = null;
            if(ans == null){
                ans = cur;
                prev = ans;
            }else{
                prev.next = cur;
                prev = cur;
            }
        }
        
        return ans;
    }
}
