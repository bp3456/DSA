public class H1 
{
    // void revese(int number[])
    // {
        // int left = 0;
        // int right = numnber.length-1;

        // while (left<=right) 
        // {
        //     System.out.print(numnber[right]+" ");
        //     right--;         
        // }

        // System.out.println("print only first and last element using two pointers");
        // int left = number[0];
        // int right = number.length-1;

        // System.out.println("first Element of the array "+left+"\n"+"Last  Element of the array "+number[right]);

        // System.out.println("\nprint only Second and Second last element using two pointers\n");
        // int left = number[1];
        // int right = number.length-2;

        // System.out.println("Second Element of the array : "+left+"\n\n"+"Second Last  Element of the array : "+number[right]);
    
    public void left(int number[])
    {
        System.out.println("Swaping first half and Second half using two pointers");
        
        for(int i = 0; i<number.length/2; i++)
        {
            System.out.print(number[i]+" ");
        }  
         
    }

    public void right(int number[])
    {  
        System.out.print(" ");
        for(int i =number.length/2; i<number.length; i++)
        {
            System.out.print(number[i]+" ");
        }
        
    }

  
    
    public static void main(String[] args) 
    {
        H1 obj = new H1();
        int number[] = {1,2,3,4,5,6,7,8,9,10};

        System.out.println("before swaping");
        obj.left(number);
        obj.right(number);

        int result[] = new int[number.length];
        int index = 0;

        int half = number.length/2;

        for(int i = half; i<number.length; i++)
        {
            result [index++] = number[i];
        }
        
        
        for(int i = 0; i<number.length/2; i++)
        {
            result [index++] = number[i];
        }

        System.out.println("\nafter swaping");

       
        for(int i = 0; i<number.length; i++)
        {
            System.out.print(result[i]+" ");
        }

       
         
    
        

    }
}
