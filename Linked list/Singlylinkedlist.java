public class Singlylinkedlist
{
    private Node head;
    private int count;

    Singlylinkedlist()
    {
        this.head = null;
        this.count = 0;
    }
    public void printAllNodes()
    {
        System.out.println();
        System.out.print("head -->");
        // list is Empty
        if(this.head == null)
        {
            System.out.print("null");
        }
        else
        {
            Node walker = this.head;
            while (walker!=null) 
            {
                System.out.print(walker.data+" -->");
                walker=walker.next;
                
            }
            System.out.print("null");
        }

    }

    public void insertAtStart(int value)
    {
        Node newNode = new Node(value);
        // #1 when list is empty
        if(this.head == null)
        {
            this.head =  newNode;
        }
        else //#2 & 3 when list are one are more
        {
            newNode.next = this.head;
            this.head = newNode;
        }

        this.count++;
    }

    void insertAtEnd(int value)
    {
        Node newNode = new Node(value);

        //when list is empty
        if(this.head == null)
        {
            this.head = newNode;
            return ;
        }
        else
        {
            Node currentNode = this.head;
            while (currentNode.next != null) 
            {
                currentNode = currentNode.next;   
            }
            currentNode.next = newNode;
        }
        this.count++;
        
        
    }

    void insertAtPosition(int value,int postion)
    {
        if(postion<1 || postion>count+1)//ask intrever
        {
            System.out.println();
            System.out.println("invalid position");
            return ;
        }

        if(postion ==1)
        {
            this.insertAtStart(value);
            return ;
        }

        if(postion == this.count+1)
        {
            this.insertAtEnd(value);
            return ;
        }

        Node currentNode = this.head;
        int count = 1;
        //step 1 - create a new node
        Node newnode = new Node(value);

        //step 2 - take the currentNode to position-1 node
        while (count < postion-1) 
        {
            currentNode = currentNode.next;
            count++; 
        }

        //step 3
        newnode.next = currentNode.next;

        //step 4
        currentNode.next = newnode;
        this.count++;

    }

    public boolean searchElement(int key)
    {
        boolean iskeyfound = false; 
        if(this.head == null)
        {
            System.out.println();
            System.out.println("List is empty");
        }
        else
        {
            Node Walker = this.head;

            while(Walker!= null)
            {
                if(Walker.data == key)
                {
                    System.out.println();
                    System.out.println("key is found : "+Walker.data);
                    iskeyfound = true;
                    break;
                }
        
                Walker = Walker.next;
            
            }

        }
        
        return iskeyfound;
    }

    void deleteAtStart()
    {
        //list is empty
        if(this.head == null)
            return;

        //single node and multiple node
        this.head = this.head.next;
        this.count--;
    }

    void deleteAtEnd()
    {
        //list is empty
        if(this.head == null)
            return;

        //list has only one node
        if(this.head.next == null)
        {
            this.head = null;
            return ;
        }

        //list has many nodes
        Node walker = this.head;
        while (walker.next.next!=null) 
        {
            walker = walker.next;
        }
        walker.next = null;
        this.count--;

    }

    void deleteAtposition(int position)
    {
        if(position < 1 || position > this.count)
        {
            System.out.println();
            System.out.println("invalid position");
            return ;
        }
        
        if(position == 1)
        {
            this.deleteAtStart();
            return ;
        }

        if(position == this.count)
        {
            this.deleteAtEnd();
            return ;
        }

        Node walker = this.head;
        int count = 1;
        while (count<position-1) 
        {
            walker = walker.next;    
            count++;
        }
        walker.next = walker.next.next;
        this.count--;
    }
    
}
