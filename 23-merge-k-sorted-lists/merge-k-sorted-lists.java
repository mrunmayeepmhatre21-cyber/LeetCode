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

        PriorityQueue<ListNode> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a.val, b.val)
            );

        // Step 1: Add all list heads
        for (ListNode node : lists) {
            if (node != null) {
                pq.add(node);
            }
        }

        // Step 2: Create result list
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        // Step 3: Process the heap
        while (!pq.isEmpty()) {

            ListNode smallest = pq.poll();

            // Attach smallest node
            tail.next = smallest;
            tail = tail.next;

            // Add next node from same list
            if (smallest.next != null) {
                pq.add(smallest.next);
            }
        }

        tail.next = null;

        return dummy.next;
    }
}