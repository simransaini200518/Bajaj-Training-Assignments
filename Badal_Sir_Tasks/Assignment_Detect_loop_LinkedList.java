/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
class Assignment_Detect_loop_LinkedList {
    public boolean hasCycle(ListNode listHead) {
        // If the list is empty or has only one node, there cannot be a cycle.
        if(listHead == null || listHead.next == null){
            return false;
        }

        // Initialize two pointers: 'slowPointer' moves one step at a time,
        // and 'fastPointer' moves two steps at a time.
        ListNode fastPointer = listHead;
        ListNode slowPointer = listHead;

        // Traverse the list with both pointers.
        // The loop continues as long as 'fastPointer' and 'fastPointer.next' are not null,
        // ensuring 'fastPointer' can always move two steps.
        while(fastPointer.next != null && fastPointer.next.next != null){
            fastPointer = fastPointer.next.next; // Move fastPointer by two steps
            slowPointer = slowPointer.next;       // Move slowPointer by one step
            
            // If 'fastPointer' and 'slowPointer' meet, it indicates a cycle is present.
            if(fastPointer == slowPointer){
                return true;
            }
        }
        // If the loop finishes, it means 'fastPointer' reached the end of the list,
        // so no cycle was found.
        return false; 
    }
}