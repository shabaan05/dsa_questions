public class Queue {
    int[] arr;
    int front, rear, size, capacity;
     Queue(int capacity){
        arr = new int[capacity];
        this.capacity = capacity;
        front =-1;
        rear = -1;
        size =0;


     }

     public void enqueue(int val){
        if(size == capacity){
            System.out.println("overflow");
            return;
        }
        rear += 1;
        arr[rear] = val;
        size++;
         System.out.println(" eneque done ");

     }
     // dequeue is remove front elemnt and return it
     public int dequeue(){
        if(size ==0){
            System.out.println("queue is empty");
            return -1;
        }
        front++; // front is -1 initially increment that and insert and 0
        int val = arr[front];
        size--;
        // java automatically do garbage colection ;
        return val;
     }
  // Peek (front element)
    public int peek() {
        if (size == 0) {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];
    }

    // Size
    public int getSize() {
        return size;
    }
     public static void main(String[] args) {
        Queue Q = new Queue(5);
        Q.enqueue(90);
        Q.enqueue(39);
        Q.enqueue(29);
        Q.enqueue(55);
        Q.enqueue(70);
        Q.enqueue(100); // overflow

        System.out.println("Dequeued: " + Q.dequeue()); // removes 90
        System.out.println("Dequeued: " + Q.dequeue()); // removes 39
        System.out.println("front elemnt: " + Q.peek()); 




     }
}
