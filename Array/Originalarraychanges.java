public class Originalarraychanges 
{
    //print Array as it is --> Original Array
    static void printArray(int arr[])
    {
        // for(int i = 0; i < arr.length; i++)
        // {
        //     System.out.println(arr[i]+" ");
        // }
        // System.err.println();

        // int i = 0;
        // while( i < arr.length) 
        // {
        //     System.out.println(arr[i]+" ");
        //     i++;
        // }

        // int i = 0;
        // do
        // {
        //     System.out.println(arr[i]+" ");
        //     i++;
        // }
        // while(i<arr.length);

    
        for (int  num : arr) 
        {
            System.out.println(num+" ");
            
        }

    }

    //lets change
    static void change(int x[])
    {
        System.out.println("Before change");

        printArray(x);
        x[0] = 999;

        System.out.println("After change");
        printArray(x);
    }

    public static void main(String[] args) 
    {
        int a[] = {10,20,30};

        System.out.println("Before calling");
        printArray(a);
        change(a);

        System.out.println("After calling change");
        printArray(a);//999,20,30

        
    }
    
}
