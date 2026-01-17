package dataStructures.linkedlist;

public class MergeSortedList {
    ListNode head;
    class ListNode{
        int val;
        ListNode next;

        ListNode(int data){
            this.val = data;
            this.next = null;
        }
    }

    ListNode mergeKLists(ListNode[] lists) {
        return null;
    }

    ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummyNode = new ListNode(-1);
        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode temp = dummyNode;

        while (temp1!=null  &&  temp2!=null){
            if(temp1.val <= temp2.val){
                temp.next = temp1;
                temp = temp1;
                temp1 = temp1.next;
            } else{
                temp.next = temp2;
                temp = temp2;
                temp2 = temp2.next;
            }
        }

        if(temp1 != null) temp.next = temp1;
        if(temp2 != null) temp.next = temp2;

        return dummyNode.next;
    }
}
