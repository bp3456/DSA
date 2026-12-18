public class Q1 
{
    private Node head;
    private int count;

    Q1()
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

    

    //********************************************************************************************** */


    //write a function to find if given SInglylinkedlist has a loop in it

    public void createaloop()
    {
        if(this.head == null)
        {
            return ;
        }
         
        
        Node walker = this.head;

        while (walker.next != null) 
        {
            walker = walker.next;  
        }
        walker.next = this.head;
    }

    boolean isloopfound()
    {
        boolean islooppresent = false;
        
        //empty list
        if(this.head == null)
        {
            System.out.println("null");
            return false;
        }

        if(this.head.next == null)
        {
            return false;
        }

        if(this.head.next == this.head)
        {
            return true;
        }

        Node fast = this.head;
        Node Slow = this.head;

        //list has loop list doent has loop
        while(fast != null && fast.next != null)
        {
            Slow = Slow.next;
            fast = fast.next.next;

            if(fast == Slow)
            {
                islooppresent = true;
                break;
            }
        }

        return islooppresent;
    }

    int getMiddleNodeValue()
    {
        if(this.head == null)
        {
            return -1;
        }

        if(this.head.next == null)
        {
            return this.head.data;
        }

        Node fast = this.head;
        Node slow = this.head;

       

        while (fast != null  && fast.next !=null) 
        {
            fast = fast.next.next;
            slow = slow.next; 
             /*  if you want left most even 
                fast = fast.next;
                slow = slow;*/
           
        }
        return slow.data;
    }

    Node getNodeAtStartAndRemoveit()
    {
        if(this.head == null)
        {
            return null;
        }

        Node firstnode = this.head;
        this.head = this.head.next;
        this.count--;

        firstnode.next = null;
        return firstnode;
        
    }

    void insertAtEnd(Node newNode)
    {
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

    public static Q1 mergeLists(Q1 firstlist , Q1 secondlist)
    {
        Q1 mergelist = new Q1();
        if(firstlist == null && secondlist == null)
        {
            return null;
        }
        if(firstlist == null)
        {
            return secondlist;
        }
        if(secondlist == null)
        {
            return  firstlist;
        }

        while(firstlist.head != null && secondlist.head != null)
        {
            Node firstNode = null;
            if(firstlist.head.data < secondlist.head.data)
            {
                //Extract node from first list
                firstNode = firstlist.getNodeAtStartAndRemoveit();
                
            }
            else
            {
                firstNode = secondlist.getNodeAtStartAndRemoveit();
            }

            mergelist.insertAtEnd(firstNode);
        }

        Q1 unfinishedList = null;
        if(firstlist.head != null) 
        {
            unfinishedList = firstlist;
        }
        else if(secondlist.head != null)
        {
            unfinishedList = secondlist;
        }

        if(unfinishedList != null)
        {
            while (unfinishedList.head != null) 
            {
                Node newnNode = unfinishedList.getNodeAtStartAndRemoveit();
                mergelist.insertAtEnd(newnNode);
                
            }

        }
        
        return mergelist;

    }
    
}
