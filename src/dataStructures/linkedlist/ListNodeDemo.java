package dataStructures.linkedlist;

public class ListNodeDemo {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    static void main() {
        // Creating a simple linked list: 2 -> 4 -> 3 -> null
        ListNode head = new ListNode(2);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);

        // Creating another simple linked list: 5 -> 6 -> 4 -> null
        ListNode head2 = new ListNode(5);
        head2.next = new ListNode(6);
        head2.next.next = new ListNode(4);

        // Add above 2 linked List and return the head of new linked list
        ListNode resultHead = addTwoNumbers(head, head2);

        //print result linked list
        while(resultHead != null) {
            System.out.print(resultHead.val + " -> ");
            resultHead = resultHead.next;
        }
        System.out.print("null");
    }

    private static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode tempNode = new ListNode(-1);
        ListNode currNode  = tempNode;
        int carry =0;
        while(l1!= null  || l2 !=null){
           int  sum = carry;
           if(l1 != null){
               sum += l1.val;
               l1 = l1.next;
           }
          if(l2 != null){
            sum += l2.val;
            l2 = l2.next;
          }
            carry = sum /10;
            currNode.next = new ListNode(sum %10);
            currNode = currNode.next;
        }
        if(carry !=0){
            currNode.next = new ListNode(carry);
        }
        return tempNode.next;
    }
}
