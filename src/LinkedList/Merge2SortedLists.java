package LinkedList;

public class Merge2SortedLists {

    public static void main(String[] arg){
        ListNode l3 = new ListNode(4,null);
        ListNode l2 = new ListNode(2, l3);
        ListNode l1 = new ListNode(1, l2);

        ListNode r3 = new ListNode(4,null);
        ListNode r2 = new ListNode(3, r3);
        ListNode r1 = new ListNode(1, r2);

        System.out.print(mergeTwoLists(l1,r1));
    }

    public static ListNode mergeTwoLists(ListNode x, ListNode y) {
        ListNode dummy = new ListNode(-1);
        ListNode current = dummy;
        while (x != null && y != null){
            if(x.val <= y.val){
                current.next = x;
                x = x.next;
            }else {
                current.next = y;
                y= y.next;
            }
            current = current.next;
        }

        current.next = (x !=null)? x:y;
        return dummy.next;
    }
}
