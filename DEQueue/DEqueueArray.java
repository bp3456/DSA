public class DEqueueArray 
{
    //step 1 : create DEqueue -- set variables
    int size;
    int front;
    int rear;
    int dequeue[]; // [] many things
    
    //step 2 : construvtor
    public DEqueueArray(int size)
    {
        this.size = size;
        dequeue = new  int[size];

        //initially 
        front = -1;
        rear = -1;

    }

    //insert from front
    public void insertFront(int value)
    {
        //step 1: check overflow
        if((front == 0  && rear == size-1) || (front == rear+1))
        {
            System.out.println("Dequeue Overflow");
            return ;
        }

        //step 2 :  if empty insert an element move rear and front
        if(front == -1)
        {
            front = rear = 0; 
        }

        //step 3: Circular movement
        else if(front == 0)
        {
            front = size-1;
        }

        //step 4 : move front
        else
        {
            front--;
        }

        //step : 5
        dequeue[front] = value;
    }

    //insert from rear
    public void insertRear(int value)
    {
        //step 1 : check over flow
        if((front == 0 && rear == size-1) || (front == rear+1))
        {
            System.out.println("Over flow");
            return ;
        }

        //step 2 :  if empty insert an element move rear and front
        if(front == -1)
        {
            front = rear = 0; 
        }

        //step 3 : circular movement
        else if( rear == size-1)
        {
            rear = 0;
        }

        //step 4: move rear
        else
        {
            rear ++;
        }

        //step 5 : insert element
        dequeue[rear] = value;
    }

    //delete from rear
    public int deleteRear()
    {
        //step 1 : check for under flow
        if( rear == -1)
        {
            System.out.println("under FLow");
            return -1;
        }

        int value = dequeue[rear];

        //step 2 : single element
        if( front == rear)
        {
            front = rear = -1;
        }

        //step 3 : circular movement
        else if( rear == 0)
        {
            rear = size-1;
        }

        //move rear
        else
        {
            rear--;
        }
        
        return value;
    }

    //delete from front
    public int deleteFront()
    {
        //step 1 : check for under flow
        if( front == -1)
        {
            System.out.println("under FLow");
            return -1;
        }

        int value = dequeue[front];

        //step 2 : single element
        if( front == rear)
        {
            front = rear = -1;
        }

        //step 3 : circular movement
        else if( front == size-1)
        {
            front = 0;
        }

        //step 4: move front
        else
        {
            front++;
        }

        return value;
    }

    public void display()
    {
        if( front == -1)
        {
            System.out.println("Deqeue is empty");
            return ;
        }

        System.out.println("Deque : ");

        int i = front; // initialize

        while (true) 
        {
          System.out.println(dequeue[i] +" ");
          
          if(i == rear)
          {
            break;
          }

          i = (i+1)%size;
            
        }
        System.out.println();

    }

}
