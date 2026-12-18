//Queue implementation using linked list
//insertion -- rear
//deletion -- front
//time complexity
//enqueue  -- O(1)
//Dequeue -- O(1)
//peek -- O(1)
//isEmpty -- O(1)
//Display -- O(n)

//Space Complexity : one node uses O(1) space
//therefore total space used is : O(n)

public class QueueLL 
{
    Node front; // null
    Node rear;  //null
    
    QueueLL()
    {
        front = null;
        rear = null;
    }

    //isEmpty()
    public boolean isEmpty()
    {
        return front == null;
    }

    //enqueue -- insert
    public void enqueue(int value)
    {
        //step 1 : create a node 
        Node newnode = new Node(value);

        //step 2 : check if is empty
        if(isEmpty())
        {
            front = newnode;
            rear = newnode;
        }

        //step - 3 :  Queue already has many nodes 
        else
        {
            // connent last node to new node
            rear.next = newnode;

            //move rear;
            rear = newnode;
        }

        System.out.println(value + " Inserted");
    }

    // dequeue -- delete node -- delete from front
    public int dequeue()
    {
        //step 1 : check is empty
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }

        //step 2 : store deleted value 
        int value  = front.data;

        //STEP 3 : move front
        front = front.next;

        //step 4: if qeue became empty rear also should point to null
        if(front == null)// queue is empty
        {
            rear = null; // to establish garbege collection
        }

        return value;
    }

    //peek() / front()
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return -1;
        }
        
        return front.data;

    }

    //display

    public void display()
    {
        if(isEmpty())
        {
            System.out.println("queue is empty");
            return ;
        }

        Node temp  = front;

        System.out.print("Front -> ");

        while (temp != null) 
        {
            System.out.print(temp.data);
            

            if(temp.next != null)
            {
                System.out.print(" -->");
            }

            temp = temp.next;
        }

        System.out.print("<-- rear");
    }
}
