package Sorting;

public class Quiksort 
{
    static int partition(int arr[],int low,int high)
    {
        int pivot = arr[low];
        int i = low;
        int j = high;

        while(i<j)
        {
            while(i<=high && arr[i]<=pivot)
            {
                i++; 
            }
            while (j>low && arr[j]>pivot)
            {
                j--;
            }
            if(i<j)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp; 
            }
        }
        //swaping pivot
        if(i>j)
        {
            int temp = arr[low];
            arr[low] = arr[j];
            arr[j] = temp;
        }
            return j;
    }
    
    static void quicksort(int arr[], int low, int high)
    {
        if(low<high)
        {
            int pivot = partition(arr, low, high);
            //sort left 
            quicksort(arr,  low, pivot-1);

            //sort right
            quicksort(arr, pivot+1, high);

        }
    }
    public static void main(String[] args) 
    {
        int arr[] = {50,80,20,70,30,60,10,40};

        quicksort(arr, 0, arr.length-1);

        for(int i = 0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
    }
    
}
