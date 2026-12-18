public class Problem 
{
    public static void rowSum(int arr[][])
    {
        int result[] = new int[arr.length];
        
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                result[i] += arr[i][j];
            }
        }

        for(int i=0; i<result.length; i++)
        {
            System.out.println("Sum of Row "+(i+1)+" : "+result[i]);
        }
        
    }

    public static void columnSum(int arr[][])
    {
        int result[] = new int[arr.length];
        
        for(int j=0; j<arr[0].length; j++)
        {
            for(int i=0; i<arr.length; i++)   
            {
                result[j] += arr[i][j];
            }
        }

        for(int i=0; i<result.length; i++)
        {
            System.out.println("Sum of Column "+(i+1)+" : "+result[i]);
        }
        
    }
    public static void main(String[] args) 
    {
        int arr[][] = {{3,5,9},{7,6,2},{4,8,1}};

        rowSum(arr);

        System.out.println();

        columnSum(arr);
        
    }
    
}
