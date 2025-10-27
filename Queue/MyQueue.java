// import java.util.Queue;
public class MyQueue {
    
    private Node front, rear;  // pointers to front and rear

    class Node {
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }

    }
    public void enqueue(int x){
        Node newNode = new Node(x);
        if(isEmpty()){
            front = rear = newNode;
        }
        rear.next = newNode;
        rear = rear.next;
        System.out.println(x + " enqueued");
    }
    public int dequeue(){
        if(isEmpty()){
            return -1;

        }
        int val  = front.data;
        front = front.next;
        return val;
    }
    public int peek(){
        if(isEmpty()){
            return -1;
        }
        int val = front.data;
        return val;
    }

 // front always points to the first element of the queue.
//When we dequeue all elements, front becomes null.
//At that moment, rear should also be updated to null (so both become null).

    public boolean isEmpty(){
        return front == null;
    }
    public static void main(String[] args) {
        MyQueue q = new MyQueue();
           q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        System.out.println("Front element: " + q.peek()); // 10
        System.out.println("Dequeued: " + q.dequeue());   // 10
        System.out.println("Dequeued: " + q.dequeue());   // 20
        System.out.println("Front element: " + q.peek()); // 30
        
    }
}
