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
    public ListNode frequenciesOfElements(ListNode head) {
        Map<Integer, Integer> freq = new HashMap<>();

        while(head != null){
            freq.put(head.val , freq.getOrDefault(head.val, 0) + 1);
            head = head.next;
        }

        ListNode node = new ListNode(0);
        ListNode dummy = node;
        for(int key : freq.values()){
            node.next = new ListNode(key);
            node = node.next;
        }
        return dummy.next;

    }
}