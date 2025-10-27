public class DeleteLl {
     public static class Node {
        int data;
        Node next;
        Node(int data1, Node next1){
            this.data = data1;
            this.next = next1;
        }
          Node(int data1){
            this.data = data1;
            this.next = null;
        }
    }
    public static Node ConvrtLl(int[] arr){
        Node head = new Node(arr[0]);
        Node mover = head;
        for(int i=1;i<arr.length;i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    } 

    public static void printLL(Node head){
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data+ " ");
            temp = temp.next;
        }
}
public static Node DeleteHead(Node head){
    if(head == null) return head;
    head = head.next;
    return head;

}
public static Node DeleteTail(Node head) {
    if(head == null) return null;
    // traver to secomd last elemnt;
    Node temp = head;
    while(temp.next.next != null){
        temp = temp.next;

    }
    temp.next = null;
return head;
}
public static Node Deletek(Node head, int k){
    if(head == null) return null;
    if(k ==1){
        head= head.next;
        return head;
    }
    Node temp = head;
    Node prev = null;
    int cnt =0;
    while (temp != null) {
        cnt++;
        if(cnt == k){
            // 2,3,4 
            // prev is 2 then temp bcame 3 and in loop 2 ->4 
            prev.next = prev.next.next;
        }
        prev = temp;
        temp = temp.next;
        
    }
    return head;
}
  public static Node insertAtHead(Node head, int val) {
        Node newNode = new Node(val);
        newNode.next = head;   // new node points to old head
        head = newNode;        // update head
        return head;
    }
      public static Node insertAtTail(Node head, int val) {
        Node newNode = new Node(val);

        // Case 1: List is empty
        if (head == null) {
            return newNode;
        }

        // Case 2: Traverse to last node
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // Link new node
        temp.next = newNode;
        return head;
    }

    // Insert at Kth Position (1-based index)
    public static Node insertAtK(Node head, int k, int val) {
        Node newNode = new Node(val);

        // Case 1: Insert at head
        if (k == 1) {
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        int cnt = 1;

        // Traverse to (k-1)th node
        while (temp != null ) {
            cnt++;
            temp = temp.next;
            if(cnt == k-1){ // we have to insert at k so stop ptr before k so we add elemnet
                break;
            }

        }

        // If position invalid
        if (temp == null) {
            System.out.println("Position out of bounds!");
            return head;
        }

        // Normal insertion
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }
public static void main(String[] args) {
     int arr[] = {2,3,4,5,6,7};
        Node head = ConvrtLl(arr);
        printLL(head);
        DeleteTail( head);
        System.out.println("after deletion");
        printLL(head);
        head = insertAtHead(head, 9); // here head in main updated to  newanode
        // bcoz changes done in function with local varaible not here so do equal to head
         System.out.println("after deletion");
         printLL(head);
         System.out.println("after insertion");
         head = insertAtK(head, 3, 99);
        printLL(head);






}
}
