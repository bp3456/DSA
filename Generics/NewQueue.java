import java.util.ArrayDeque;

public class NewQueue 
{
    ArrayDeque<Integer> inputstack = new ArrayDeque<>();
    ArrayDeque<Integer> outputstack = new ArrayDeque<>();

    public void enqueue(Integer data)
    {
        inputstack.push(data);
    }
    
    public Integer dequeue()
    {
        //1. When both stacks are empty Queue is empty - return -1
        //2. when output stack is not empty then just pop from this and return
        //3. when output stack is empty and inputStack is not empty
           //3.1 - pop elements from inputStack one by one and push there to outputStack
           //3.2 - pop from outputStack and return

        if(inputstack.isEmpty() && outputstack.isEmpty())
        {
            return -1;
        }
        if(!outputstack.isEmpty())
        {
            return outputstack.pop();
        }
        while (!inputstack.isEmpty()) 
        {
            outputstack.push(inputstack.pop());   
        }
        return outputstack.pop();
    }

    public Integer peek()
    {
        return outputstack.peek();
    }

    public void display()
    {
        for (Integer values : outputstack) 
        {
            System.out.println(values);
        }
    }
    
    public static void main(String[] args) 
    {
        NewQueue queue = new NewQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        
        System.out.println(queue.peek());


        
    }
}
