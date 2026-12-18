 //Circular using array
    //Approch :
    // 1. one array loacation is left empty -- sacrifice
    // bcoz : to handle empty and full case
    // 2. front points to the empty loactions before the first element
    // 3. rear points to last inserted elements
    // Empty condition : front  == rear
    // full condition :n (rear+1)% size
    // because onr loaction is always empty, an array of size N can Store only N-1 elemnts
    //time complexity:
    //enque = O(1)
    //deque = O(1)
    // space : O(n)

public class Circular 
{
    int size;
    int front;
    int rear;
    int queue[];

    //constructor : create a circularqueue in this case
    //intially front and rear are = 0
    // queue is empty
    Circular(int size)
    {
        this.size = size;
        queue = new int[size];
        rear = 0;
        front = 0;
    }
    
    // check for if queue is full
    //queue becomes full when the next position to rear becomes qaual to front

    public boolean isfull()
    {
        return (rear+1)%size == front;
    }

    //check empty
    //queue becomes empty when front points to position of rear
    public boolean isempty()
    {
        return front == rear;
    }

    //enque - inserts an element
    //steps :
    // 1. Check if the queue is full
    // 2. Move rear one step ahead
    // 3. queue[rear] = value
    public void enqueue(int value)
    {
        if(isfull())
        {
            System.out.println("que is full");
            return;
        }

        rear = (rear+1) % size;
        queue[rear] = value;
    }

    //dequeue -- deletes elements
    // step :
    // 1. check for empty
    // 2. move front
    // 3. return deleted element
    public int dequeue()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        front = (front+1)%size;
        return queue[front]; 
    }

    //see what at front -- front() / peek()
    //returns the front element without removing it.
    public int front()
    {
        if(isempty())
        {
            System.out.println("queue is Empty");
            return -1;
        }

        return queue[(front+1)%size];
    }

    //display
    public void display()
    {
        if(isempty())
        {
            System.out.println("Queue is empty");
            return ;
        }

        int i = (front+1)%size;
        do 
        {
            System.out.println(queue[i]+" "); 
            
            i = (i+1)%size;
        } 
        while (i != (rear+1)%size);
    }
}
