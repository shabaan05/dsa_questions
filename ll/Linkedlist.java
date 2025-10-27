

public class Linkedlist {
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
        for(int i=0;i<arr.length;i++){
            Node temp = new Node(arr[i]);
            mover.next = temp;
            mover = temp;
        }
        return head;
    } 
    
    public static void main(String[] args) {

        // cant acess non static inner class in static main class so make instant of outer class then execute
        int arr[] = {2,3,4,5,6,7};
        Node head = ConvrtLl(arr);
        
        Node temp = head;
while (temp != null) {
        System.out.print(temp.data + "->");
        temp = temp.next;
}
    }
}

