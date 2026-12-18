/*Write a function which accepts a set of numbers and a target sum, 
 and tries to find if there are two numbers whose sum is equal to the target sum. 
 Please note that numbers are not sorted. Also, the target sum can be of two numbers which are apart */ 

 
public class SpriseTest 
{
    public static  int[] findTwonumbersOfTarhgetSum(int arr[], int target)
    {
        int temp[] = new int[2];
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr.length; j++)
            {
                if((arr[i]+arr[j]) == target)
                {
                    temp[0] = arr[i];
                    temp[1] = arr[j];
                }
            }
        }

        return temp;

    }
    public static void main(String[] args) 
    {
        int arr[] = {10,20,5,100,50,9,8,25,60};

        int Target = 13;

        int result1[] = findTwonumbersOfTarhgetSum(arr, Target);

        for (int arrr1 : result1) 
        {
            System.out.print(arrr1 +" ");
            
        }        
    }
    
}
