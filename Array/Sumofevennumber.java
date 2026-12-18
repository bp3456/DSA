public class Sumofevennumber 
{
    public static int sumOfEvenNumbers(int number[])
    {   int sum = 0;
       
        for(int i = 0; i<number.length; i++)
        {
            if(number[i]%2 == 0)
            {
                
                sum += number[i];
            }
            
        }

        return sum;
    }
    public static void main(String[] args) 
    {
        int number[] = {10,3,4,5,7,8};

        int result = sumOfEvenNumbers(number);

        System.out.println("sum of even numbers "+result);
        
    }
    
}
