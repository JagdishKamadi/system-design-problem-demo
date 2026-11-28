public class TestClass {
    public static void main(String[] args) {
        int[] arr = {1, 90, -56, 45, 10};
        ListNode head = buildList(arr);
        printList(head);
        ListNode reverseNode = reverseNode(head);
        printList(reverseNode);
    }


    private static ListNode buildList(int[] arr) {
        if (arr == null) {
            return null;
        }
        int size = arr.length;
        if (size == 1) {
            return new ListNode(arr[0]);
        }
        ListNode head = new ListNode(arr[0]);
        ListNode dummy = head;

        for (int i = 1; i < size; i++) {
            dummy.next = new ListNode(arr[i]);
            dummy = dummy.next;
        }
        return head;
    }

    private static void printList(ListNode head) {
        if (head == null) {
            System.out.println("[]");
            return;
        }
        System.out.print("[");
        ListNode travelNode = head;
        while (travelNode.next != null) {
            System.out.print(travelNode.value + ", ");
            travelNode = travelNode.next;
        }
        System.out.println(travelNode.value + "]");
    }

    private static ListNode reverseNode(ListNode head) {
        if (head == null) {
            return head;
        }
        ListNode prev = null;
        ListNode current = head;
        while (current != null) {
            ListNode nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        return prev;
    }
}
