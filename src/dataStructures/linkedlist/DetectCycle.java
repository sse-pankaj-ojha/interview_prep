package dataStructures.linkedlist;

public class DetectCycle {
    Node head;
    class Node{
        int data;
        Node next;

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    static void main() {
        DetectCycle list = new DetectCycle();
        list.head = list.new Node(1);
        list.head.next = list.new Node(2);
        list.head.next.next = list.new Node(3);
        list.head.next.next.next = list.new Node(4);
        list.head.next.next.next.next = list.head.next; // Creating a cycle

        if (list.hasCycle(list.head)) {
            System.out.println("Cycle detected in the linked list.");
        } else {
            System.out.println("No cycle detected in the linked list.");
        }
    }

    public boolean hasCycle(Node head){
        if(head ==null)
            return false;

        Node slow = head;
        Node fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast =fast.next.next;
            if(fast == slow){
                return true;
            }
        }
        return false;
    }
}
