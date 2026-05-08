import java.util.*;
public class Assignment_starting_node_loop {
    public ListNode detectCycle(ListNode headNode) {
        // Detects loop start node using Floyd's cycle finding algorithm.
        ListNode fastPtr = headNode;
        ListNode slowPtr = headNode;
        
        while(fastPtr != null && fastPtr.next != null){
            fastPtr = fastPtr.next.next;
            slowPtr = slowPtr.next;
            if(slowPtr == fastPtr){
                ListNode ptrA = headNode;
                ListNode ptrB = fastPtr;
                while(ptrA != ptrB){
                    ptrA = ptrA.next;
                    ptrB = ptrB.next;
                }
                return ptrA;
            }
        }
        return null;
    }
}