public class Arrayoperrations
{
    // Blueprint
    int array[];
    int length;
    int rightIndex;

    public Arrayoperrations()
    {   //decoration
        length =5;
        array = new int[length];
        rightIndex = 0;// this is size of the array = number of elements in an array
    }

    // insert at end
    public  void insertAtEnd( int value)
    {   
        //Array is full
        if(rightIndex == length)
        {
            System.out.println("Array is full");
            return ;
        }
        else
        {
            array[rightIndex] = value;
            rightIndex++;
        }
    }
        
    //insert at start
    public  void insertAtAtStart(int value)
    {
        if(rightIndex==length)
        {
            System.out.println("Array is full");
            return ;
        }
        else
        {
            //shift elements
            for(int i =rightIndex-1; i>=0; i--)
            {
                array[i+1]=array[i];
            }
            //insert
            array[0]= value;
            rightIndex++; // increase size you have inserted onr Extra element
        }
    }

    //insert at any positon
    public void insertAtPosition(int position,int value)
    {
       
        if(rightIndex==length)
        {
            System.out.println("Array is full");
            return ;
        } 

        //edge cases
        if(position < 0 ||position > rightIndex)
        {
            System.out.println("Invalid position");
            return ;
        }
        //shift and insert
        
        for(int i=rightIndex-1; i>=position; i--)
        {
            array[i+1]=array[i];
            
        }
        array[position] = value;
        rightIndex++;
        
    }

    //******** Deletion******************
    //delete at end

    public  void deleteFromEnd()
    {
        if(rightIndex == 0)
        {
            System.out.println("Empty");
            return;
        }

        rightIndex--;
        array[rightIndex]=0;
    } 

    public void delteFromStart()
    {
        if(rightIndex==0)
        {
            System.out.println("Array is Empty");
            return ;
        }
        
        for(int i = 0; i<rightIndex-1; i++)
        {
            array[i]=array[i+1];
        }
        rightIndex--;
        array[rightIndex]=0;
    }

    //delete at any position 
    public   void deleteFromAnyPosition(int position)
    {
        if(rightIndex == 0)
        {
            System.out.println("Array Is Empty");
            return ;
        }
        if(position<0 || position>rightIndex)
        {
            System.out.println("Invalid Position");
            return ;
        }
        for(int i = position; i<rightIndex-1; i++)
        {
            array[i]= array[i+1];
        }
        rightIndex--;
        array[rightIndex]=0;
    }

    public void printElements()
    {
        System.out.println("enter\tValue");
        for(int i = 0; i<length; i++)
        {
            System.out.println(i+"\t"+array[i]);
        }
        System.out.println("size :"+rightIndex);
    }

    

    
    
    
}
