package LinkedList;

public class ReverseLinkedList {

    public static void main(String[] arg){
        ListNode l5 = new ListNode(5, null);
        ListNode l4 = new ListNode(4, l5);
        ListNode l3 = new ListNode(3, l4);
        ListNode l2 = new ListNode(2, l3);
        ListNode l1 = new ListNode(1,l2);
        reverseList(l1);
    }

    public static ListNode reverseList(ListNode head) {
        if(head == null || head.next == null)
            return head;

        ListNode temp = reverseList(head.next);

        head.next.next = head;
        head.next = null;
        return temp;
    }
}
