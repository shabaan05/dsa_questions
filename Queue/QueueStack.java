import java.util.Queue;
import java.util.*;
// using queuue implement stack
class QueueStack {
    Queue<Integer> q = new LinkedList<>();

    public void push(int x) {
      q.add(x);

      for(int i=0;i<q.size()-1;i++){
        q.add(q.remove());
      }
    }

   // Pop operation
    public int pop() {
        if (q.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return q.remove(); // remove from front
    }

        // Peek operation
    public int peek() {
        if (q.isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return q.peek(); // just look front element
    }
      // Check if empty
    public boolean isEmpty() {
        return q.isEmpty();
    }

    // Method to return the top of stack
    public int top() {
        // Return front element
        return q.peek();
    }

   



    public static void main(String[] args) {
        QueueStack stack = new QueueStack();
         stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());       // 30
        System.out.println("Popped: " + stack.pop());       // 20
        System.out.println("Top element: " + stack.peek()); // 10
     
        }
    }
    

