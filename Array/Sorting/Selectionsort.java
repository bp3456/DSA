package Sorting;
public class Selectionsort 
{   
    public static void printArray(int arr[])
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    //Static code

    public static void selectionSort(int arr[])
    {
        for(int i = 0; i<arr.length-1; i++)
        {
            int Minindex = i;

            for(int j=i+1; j<arr.length; j++)
            {
                if(arr[j]< arr[Minindex])
                {
                    Minindex = j;
                }
            }

            int temp = arr[i];
            arr[i] = arr[Minindex];
            arr[Minindex]= temp;

            //display array after every pass
            System.out.print("\nPass "+(i+1)+":");
            printArray(arr);
        }

    }


    public static void main(String[] args) 
    {
        int arr[] = {9,4,8,5,6,3,7,2,1};

        System.out.println("Before sorting");

        printArray(arr);

        selectionSort(arr);

        System.out.println("\nAfter sorting");
        printArray(arr);
        
    }
    
}
