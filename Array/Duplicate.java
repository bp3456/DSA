public class Duplicate 
{
    // for sorted array
    public static int  duplicate(int arr[])
    {
        int duplicate = 0;
        for(int i = 0; i<arr.length-1; i++)
        {  
           if(arr[i] == arr[i+1])
           {
            duplicate = arr[i];
            break;
           }
        }
        return duplicate;
    }

    //for unsorted array
    public static int  duplicate1(int arr1[])
    {
        int duplicate = 0;
        for(int i = 0; i<arr1.length; i++)
        { 
            for(int j = 1; j<arr1.length; j++)
            {
                if(arr1[i] == arr1[j])
                {
                duplicate = arr1[i];
                break;
                }
            }
            if(duplicate !=0)
            {
                break;
            }
        }
        return duplicate;
    }
    public static void main(String[] args) 
    {
        int arr[] = {1,2,3,4,5,5};
        int arr1[] = {1,2,1,5,4,5};
        int result = duplicate(arr);
        int result1 = duplicate1(arr1);
        System.out.println(result);
        System.out.println(result1);
        
    }
    
}
