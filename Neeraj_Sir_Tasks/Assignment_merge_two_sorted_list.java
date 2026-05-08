
  import java.util.*;

class ListNode {
      int val;
      ListNode next;
      ListNode() {}
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 }
 
class Assignment_merge_two_sorted_list {
    public ListNode mergeTwoLists(ListNode listA, ListNode listB) {
        // Merges two sorted linked lists.
        ListNode dummyNode = new ListNode(0);
        ListNode currPtr = dummyNode;
        
        while(listA != null && listB != null){
            if(listA.val <= listB.val){
                currPtr.next = listA;
                listA = listA.next;
            }
            else{
                currPtr.next = listB;
                listB = listB.next;
            }
            currPtr = currPtr.next;
        }
        while(listA != null){
            currPtr.next = listA;
            listA = listA.next;
            currPtr = currPtr.next;
        }
        while(listB != null){
            currPtr.next = listB;
            listB = listB.next;
            currPtr = currPtr.next;
        }
        return dummyNode.next;
    }
}