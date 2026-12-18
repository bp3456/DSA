package Sorting;
public class Insertionsort 
{
    public static void printElements(int arr[])
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }

    public static void insertionSort(int arr[])
    {
        for(int i = 1; i<arr.length; i++)
        {
            int key = arr[i];

            int j = i-1;

            while(j>=0 && arr[j]>key)
            {
                arr[j+1] = arr[j];
                j--;
            }

            arr[j+1] = key;


             //display array after every pass
            System.out.print("\nPass "+(i)+":");
            printElements(arr);
        }

    }


    public static void main(String[] args) 
    {
        int arr[] = {50,20,40,10,30};

        System.out.println("Before insertion sort");
        printElements(arr);

        insertionSort(arr);

        System.out.println("\n\nafter insertion sort");
        printElements(arr);



        
    }
    
}
