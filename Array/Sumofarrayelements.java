public class Sumofarrayelements 
{
    public static int findSumOfArray(int number[])
    {
        if(number == null || number.length==0)
        {
            return 0;
        }
        int sum = 0;

        for(int i=0; i<number.length; i++)
        {
            sum = sum+number[i];
        }

        return  sum;
    }
    public static void main(String[] args) 
    {
        int number[] = {10,2,6,5,3,8,7,9,4,6,1,2,5,4,4,6,};

        int result = findSumOfArray(number);

        System.out.println("Sum of the Array "+result);
        
    }
    
}
