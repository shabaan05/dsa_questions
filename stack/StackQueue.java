import java.util.Stack;
public class StackQueue {
    // using stack implement queue
    public Stack<Integer>s1;
    public Stack<Integer>s2;
    public StackQueue(){
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void enqueue(int x){
        s1.push(x);
        System.out.println("pushed succesfully");
    }
    // dequue : push to s2 from s1 then it get reversed and by pop get top elemnt whoch is front taht is what dequeue is : remove front and return;
    public int dequeue(){
        if(s1.isEmpty() && s2.isEmpty()){
            return -1;
        }
        if(s2.isEmpty()){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }
         return s2.pop(); // it remove front elemnt and return (pop method from stack)

    }

    public int peek(){
         if(s1.isEmpty() && s2.isEmpty()){
            return -1;
        }
        if(s2.isEmpty()){
            while(!s1.isEmpty()){
                s2.push(s1.pop());
            }
        }
        return s2.peek();
    }
    public static void main(String[] args) {
        StackQueue q = new StackQueue();
        q.enqueue(34);
                q.enqueue(30);
                q.dequeue();


        
    }
}
