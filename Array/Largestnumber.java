public class Largestnumber 
{
    public static  int findLargest(int [] number)
    {
        int largest = number[0];

        for(int i = 1; i<number.length; i++)
        {
            if(number[i]>largest)
            {
                largest=number[i];
            }
        }
        if(largest == 0)
        {
            return  0;
        }
        else
        {
        return largest;
        }
    }
    public static void main(String[] args) 
    {
        int [] number  = {};

        int result = findLargest(number);

        if(result == 0)
        {
            System.out.println("no elements");
        }
        else
        {
        System.out.println(result);
        }
    }
    
}
