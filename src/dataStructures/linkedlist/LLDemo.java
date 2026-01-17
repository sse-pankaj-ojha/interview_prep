package dataStructures.linkedlist;

public class LLDemo {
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
        LLDemo demo = new LLDemo();
        demo.addFirst(4);
        demo.addFirst(3);
        demo.addFirst(2);
        demo.addFirst(1);

        //demo.printList(demo.head);

        demo.addLast(5);
        demo.addLast(6);

        demo.printList(demo.head);

        //demo.delete(3);
        //demo.printList(demo.head);

        demo.head = demo.revereList(demo.head);
        demo.printList(demo.head);


    }

    //addFirst
    void addFirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    //addLast
    void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = newNode;
            return;
        }
        Node currNode  = head;
        while(currNode.next != null) {
            currNode = currNode.next;
        }
        currNode.next = newNode;

    }


    //delete
    void delete(int data){
        if(head == null)
            return;

        Node currNode = head;
        Node prev = currNode;
        while(currNode != null){
            if(currNode.data == data){
                prev.next = currNode.next;
                return;
            }
            prev = currNode;
            currNode = currNode.next;

        }
    }

    //printList
    void printList(Node head){
        Node currNode = head;
        while(currNode != null){
            System.out.print(currNode.data + "-->");
            currNode = currNode.next;
        }
        System.out.println("NULL");
    }

    //reverse List
    Node revereList(Node head){
        if(head == null || head.next == null)
            return head;

        Node newNode = revereList(head.next);
        head.next.next = head;
        head.next = null;
        return newNode;

    }
}
