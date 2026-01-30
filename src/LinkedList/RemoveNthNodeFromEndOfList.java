package LinkedList;

public class RemoveNthNodeFromEndOfList {

    public static void main(String[] arg){

        ListNode r5 = new ListNode(5, null);
        ListNode r4 = new ListNode(4, r5);
        ListNode r3 = new ListNode(3, r4);
        ListNode r2 = new ListNode(2, r3);
        ListNode r1 = new ListNode(1, r2);

        System.out.print(removeNthFromEnd(r1,3));
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode left = dummy;
        ListNode right = dummy;

        int x = 0;

        while (x<=n){
            right = right.next;
            x++;
        }

        while (right != null){
            left = left.next;
            right = right.next;
        }

        left.next = left.next.next;
        return dummy.next;
    }
}
