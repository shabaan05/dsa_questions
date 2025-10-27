class ListNode {
    int data;
    ListNode next;
    ListNode prev;

    ListNode(int data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}

class Solution {
    // Function to reverse a DLL
    public ListNode reverseDLL(ListNode head) {
        if (head == null || head.next == null) return head;

        ListNode current = head;
        ListNode temp = null;

        while (current != null) {
            // Swap next and prev
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;

            // Move to the next node (which is prev after swap)
            current = current.prev;
        }

        // New head = last processed node's prev
        if (temp != null) {
            head = temp.prev;
        }
        return head;
    }
}

public class ReverseDll {
    // Utility function to print DLL
    public static void printList(ListNode head) {
        ListNode temp = head;
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Utility function to insert at end
    public static ListNode insertEnd(ListNode head, int data) {
        ListNode newNode = new ListNode(data);
        if (head == null) return newNode;

        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
        return head;
    }

    public static void main(String[] args) {
        ListNode head = null;

        // Create DLL: 1 <-> 2 <-> 3 <-> 4 <-> 5
        head = insertEnd(head, 1);
        head = insertEnd(head, 2);
        head = insertEnd(head, 3);
        head = insertEnd(head, 4);
        head = insertEnd(head, 5);

        System.out.println("Original DLL:");
        printList(head);

        // Reverse DLL
        Solution sol = new Solution();
        head = sol.reverseDLL(head);

        System.out.println("Reversed DLL:");
        printList(head);
    }
}
