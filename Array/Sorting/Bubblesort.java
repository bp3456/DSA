package Sorting;
public class Bubblesort 
{
    public static  void printArray(int arr[])
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

    //Bubble sort logic
    public static  void bubbleSort(int arr[])//5,4,3,2,1
    {
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j<arr.length-1-i; j++)
            {
                if(arr[j]>arr[j+1])

                {
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1]=temp;
                }
            }
              //display array after every pass
            System.out.print("\n Pass "+(i+1)+":");
            printArray(arr);
        }
    }
    public static void main(String[] args) 
    {
        //int arr[]={5,1,3,4,6,2};
        int arr[]={5,4,3,2,1};

        System.out.println("Before sorting");
        printArray(arr);

        bubbleSort(arr);

        System.out.println("after Sorting");

        printArray(arr);
        
    }
    
}
