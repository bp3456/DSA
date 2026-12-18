public class Add 
{
    public static void printArrayElements(int arr[][])
    {
        for(int i=0; i<arr.length;i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
    //add Two matrix
    public  int[][] addTwoMatrix(int a[][], int b[][])
    {
        int result[][] = new int[a.length][b[0].length];
        for(int i=0; i<a.length; i++)
        {
            for(int j=0; j<b.length; j++)
            {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        
        return result;
    }

    public static void main(String[] args) 
    {
        Add Sc = new Add();

        int a[][] = {{1,2,3},{4,5,6},{7,8,9}};
        int b[][] = {{9,8,7},{6,5,4},{3,2,1}};
        int Result[][] = Sc.addTwoMatrix(a,b);
        
        printArrayElements(Result);
    }
    
}
