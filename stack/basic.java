import java.util.Stack;
// this is stack scratch implemetation using array we can simpy import stack class can use that .
public class basic {
       int arr[];
        int top;
        int capacity;
        // constructor
         basic(int size) {
        this.arr = new int[size];  // initialize class field
        this.capacity = size;      // assign to class field
        this.top = -1;             // initialize top
    }
        // push opertion 
        public void push(int val){
            if(top == capacity -1){
                System.out.println("stack is overflow");
            }else{
                arr[++top] = val;
            }
        }
         public int pop(){
            if(top == -1){
                System.out.println("stack is empty");
                return -1;
            }
            int val= arr[top];
            top--;
            return val;
         }

         public int peek(){
            if(top == -1){
                System.out.println("stack is empty");
            }
         return arr[top];
            
         }
        
     

        public static void main(String[] args) {
        basic stack = new basic(5);

        stack.push(10);
                stack.push(99);

        stack.push(20);
        stack.push(30);
        

        System.out.println("Popped: " +  stack.pop()); // removes 30
        System.out.println("Popped: " +  stack.pop()); // removes 20
        System.out.println("Top element: " + stack.peek()); // 10
    }
}
