package LinkedList;

public class LinkedListCycle {
    public static void main(String[] arg){

        ListNode r4 = new ListNode(4);
        ListNode r3 = new ListNode(3, r4);
        ListNode r2 = new ListNode(2, r3);
        ListNode r1 = new ListNode(1, r2);

        r4.next = r3;

        System.out.print(hasCycle(r1));
    }

    public static boolean hasCycle(ListNode head) {
        if(head == null || head.next == null)
            return false;

        ListNode slow = head;
        ListNode fast = head;

        while (slow != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast)
                return true;
        }
        return false;
    }
}
