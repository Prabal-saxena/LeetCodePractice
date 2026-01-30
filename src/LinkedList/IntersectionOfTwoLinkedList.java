package LinkedList;

public class IntersectionOfTwoLinkedList {

    public static void main(String[] arg){

        ListNode c3 = new ListNode(9, null);
        ListNode c2 = new ListNode(8, c3);
        ListNode c1 = new ListNode(7, c2);

        ListNode l3 = new ListNode(6, c1);
        ListNode l2 = new ListNode(5, l3);
        ListNode l1 = new ListNode(4, l2);

        ListNode r3 = new ListNode(3, c1);
        ListNode r2 = new ListNode(2, r3);
        ListNode r1 = new ListNode(1, r2);

        System.out.print(getIntersectionNode(l1,r1).val);
    }

    public static ListNode getIntersectionNode(ListNode l1, ListNode r1) {

        ListNode headA = l1;
        ListNode headB = r1;

        if(l1 == null && r1 == null)
            return null;

        int lenA = 0;
        int lenB = 0;

        while (headA != null){
            lenA++;
            headA = headA.next;
        }

        while (headB != null){
            lenB++;
            headB = headB.next;
        }

        int difference = Math.max(lenA, lenB) - Math.min(lenA, lenB);

        if(lenA > lenB){
            while (difference>=1){
                l1 = l1.next;
                difference--;
            }
        }else {
            while (difference>=1){
                r1 = r1.next;
                difference--;
            }
        }

        while (l1.next != null || r1.next != null){
            if(l1 == r1)
                return l1;
            else{
                l1 = l1.next;
                r1 = r1.next;
            }
        }
        return null;
    }
}
