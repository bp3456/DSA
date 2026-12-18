public class QueueArray 
{
    int size;
    int front;
    int rear;
    int queue[];

    QueueArray(int size)
    {
        this.size = size;
        
        queue = new int[size];
        front = -1;
        rear = -1;
    }

    //enqueue
    public void enequeue(int value)
    {
        if(isfull())
        {
            System.out.println("queue is full");
            return ;
        }

        rear++;

        queue[rear] = value;

        System.out.println(value + "Inserted");
    }

    //dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        front++;
        return queue[front];
    }

    //isEmpty
    public boolean isEmpty()
    {
        return front==rear;
    }

    //is full
    public boolean isfull()
    {
        return rear==size-1;
    }
    
    //first element
    public int first()
    {
        if(isEmpty())
        {
        System.out.println("Queue is Empty");
        return -1;
        }

        return queue[front+1];
    }

    //last element
    public int last()
    {
        if(isEmpty())
        {
            System.out.println("Queue Empty");
            return -1;
        }

        return queue[rear];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("nothing is Display");
            return ;
        }

        System.out.println("Front");

        for(int i = front+1; i<=rear; i++)
        {
            System.out.println(queue[i]);
            System.out.println(".........");
        }

        System.out.println("Rear");
    }
}
