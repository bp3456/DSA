public class Stack 
{
    int size;
    int top;
    int stack[];

    Stack(int size)
    {
        this.size = 5; //this is keyword adu
        top = -1;
        stack = new int[size];

    }

    //isEmpty
    boolean isEmpty()
    {
        return top == -1;
    }
    
    //isFull
    boolean isFull()
    {
        return top == size-1;
    }

    //push()
    void push(int value)
    {
        if(isFull())
        {
           System.out.println("Stack is Full");
           return; 
        }
        
        top++;
        stack[top] = value;
        

        System.out.println(value+" inserted into stack");
    }

    //pop()
    int pop()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return -1;
        }

        int value = stack[top];
        top--;

        return value;
    }

    //stack top()
    int stacktop()
    {
        if(isEmpty())
        {
            System.out.println("stack is Empty");
            return -1;
        }

        return stack[top];
    }

    //peek()
    int peek(int postion)
    {
        int index = top - postion + 1;

        if(index < 0 || index > top)
        {
            System.out.println("Invalid index");
            return -1;
        }

        return stack[index];

    }

    //display()
    void display()
    {
        if(isEmpty())
        {
            System.out.println("stack is empty");
            return ;
        }

        System.out.println("\nstack elements");

        for(int i = top; i>=0; i--)
        {
            System.out.println(stack[i]);
        }
    }
}
