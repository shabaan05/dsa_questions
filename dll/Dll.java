
public class Dll {
    public static class Node {
        int data;
        Node next;
        Node back;

        Node(int data1, Node next1, Node back1){
            this.data = data1;
            this.next = next1;
            this.back = back1;
        }
        Node(int data1){
            this.data = data1;
            this.next = null;
            this.back = null;
        }
    }

    // Convert array to Doubly Linked List
    public static Node ConvrtLl(int[] arr){
        if(arr.length == 0) return null;
        Node head = new Node(arr[0]);
        Node prev = head;
        for(int i=1; i<arr.length; i++){
            Node temp = new Node(arr[i], null, prev);
            prev.next = temp;
            prev = temp;
        }
        return head;
    }

    // Print Linked List
    public static void printLL(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if(temp.next != null) System.out.print(" <-> ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Delete head
    public static Node deleteHead(Node head){
        if(head == null || head.next == null) return null;
        Node temp = head;
        head = head.next;
        head.back = null;
        temp.next = null;
        return head;
    }

    // Delete tail
    public static Node deleteTail(Node head){
        if(head == null || head.next == null) return null;
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        Node prev = temp.back;
        prev.next = null;
        temp.back = null;
        return head;
    }

    // Delete kth node (1-based index)
    public static Node deleteK(Node head, int k){
        if(head == null) return null;
        if(k == 1) return deleteHead(head);

        Node temp = head;
        int cnt = 1;
        while(temp != null && cnt < k){
            temp = temp.next;
            cnt++;
        }
        if(temp == null) return head; // k > length

        Node prev = temp.back;
        Node front = temp.next;

        if(prev != null) prev.next = front;
        if(front != null) front.back = prev;

        temp.next = null;
        temp.back = null;

        return head;
    }

    // Insert at head
    public static Node insertHead(Node head, int val){
        Node newNode = new Node(val);
        if(head == null) return newNode;
        newNode.next = head;
        head.back = newNode;
        return newNode;
    }

    // Insert at tail
    public static Node insertTail(Node head, int val){
        Node newNode = new Node(val);
        if(head == null) return newNode;

        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.back = temp;
        return head;
    }
    // at k
    public static Node insertAtK(Node head, int k, int val) {
    Node newNode = new Node(val);

    // Case 1: empty list
    if (head == null) {
        if (k == 1) return newNode;
        else {
            System.out.println("Position out of range");
            return head;
        }
    }

    // Case 2: insert at head
    if (k == 1) {
        newNode.next = head;
        head.back = newNode;
        return newNode;
    }

    // Traverse to (k-1)th node
    Node temp = head;
    int cnt = 1;
    while (temp != null && cnt < k-1) {
        temp = temp.next;
        cnt++;
    }

    // Case 3: position greater than length+1
    if (temp == null) {
        System.out.println("Position out of range");
        return head;
    }

    // Case 4: insert at the end
    if (temp.next == null) {
        temp.next = newNode;
        newNode.back = temp;
        return head;
    }

    // Case 5: insert in the middle
    Node front = temp.next;
    temp.next = newNode;
    newNode.back = temp;
    newNode.next = front;
    front.back = newNode;

    return head;
}


    public static void main(String[] args) {
        int arr[] = {2,3,4,5,6,7,8};
        Node head = ConvrtLl(arr);

        System.out.println("Original List:");
        printLL(head);

        System.out.println("\nAfter deleting head:");
        head = deleteHead(head);
        printLL(head);

        System.out.println("\nAfter deleting 3rd node:");
        head = deleteK(head,3);
        printLL(head);

        System.out.println("\nAfter inserting at head:");
        head = insertHead(head,23);
        printLL(head);

        System.out.println("\nAfter inserting at tail:");
        head = insertTail(head,88);
        printLL(head);
        head = insertAtK(head, 2, 33);
        printLL(head);
    }
}
