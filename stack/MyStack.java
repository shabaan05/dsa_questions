class MyStack {
    // Node class inside MyStack
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;  // points to top element

    public MyStack() {
        top = null;
    }

    // Push operation   // just dont think abt first node later more node will come like this logic recognise 
    public void push(int x) {
       Node newNode = new Node(x);
       newNode.next = top;  // link new node to previous top
       top = newNode; // poimt top to newnode added
       System.out.println("pushed" + x);

    }

    // Pop operation
    public int pop() {
        if(isEmpty()){
            return -1;
        }
        int val = top.data ; // store value of top in variable 
        top = top.next;
        return val;
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    // Check if empty
    public boolean isEmpty() {
        return top == null;
    }

    // Main method inside same class
    public static void main(String[] args) {
        MyStack stack = new MyStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element: " + stack.peek()); // 30
        System.out.println("Popped: " + stack.pop());       // 30
        System.out.println("Popped: " + stack.pop());       // 20
        System.out.println("Top element: " + stack.peek()); // 10
    }
}

