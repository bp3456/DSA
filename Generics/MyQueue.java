import java.util.ArrayList;

public class MyQueue 
{
    int Size;
    
    ArrayList<Integer> values;

    MyQueue(int size)
    {
        this.Size = size;
        
        values = new ArrayList<>();
    }

    public void enqueue(int data)
    {
        if(this.values.size() == this.Size)
        {
            System.out.println("Queue is full");
            return ;
        }
        
        this.values.addLast(data);
    }

    public Integer dequeue()
    {
        if(this.values.size()==0)
        {
            System.out.println("queue is full");
            return -1;
        }

        return this.values.removeFirst();

    }

    public Integer peek()
    {
        if(this.values.size()==0)
        {
            System.out.println("queue is full");
            return -1;
        }

        return this.values.getFirst();

    }

    public boolean isEmpty()
    {
        return (this.values.size()==0);
    }

    public boolean isFull()
    {
        return (this.values.size() == this.Size);
    }

    public void display()
    {
        for (int value1 : values) 
        {
            System.out.println(value1);   
        }
    }
    
}
