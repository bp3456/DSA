package Searching;
import java.util.Scanner;

public class Binarysearch 
{
    static  int binarySearch(int numbers[], int key)
    {
        //edgecase 1
        if(numbers==null)
        {
            System.out.println("Array reference is null");
            return -1;
        }
        //edgecase -2
        if(numbers.length==0)
        {
            System.out.println("Array is empty");
            return 0;
        }

        int low = 0;
        int high = numbers.length-1;

        while(low<=high)
        {
            int mid = low+(high-low)/2; // mid index calculated
            
            if(numbers[mid]==key)
            {
                return mid;
            }
            else if(key<numbers[mid]) // comparing
            {
                high = mid-1;
            }
            else //comparing
            {
                low=mid+1;
            }                   
        }
        //if not found
        return -1;
    }
    public static void main(String[] args) 
    {
        int number[] = {} ;
        //null
        //empty
        //1element
        //100
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Elemnet to search");

        int key = sc.nextInt();

        int index = binarySearch(number, key);

        if(index !=-1)
        {
            System.out.println("Element is found at index : "+index);
        }
        else
        {
            System.out.println("Elemnet is not found");
        }

        sc.close();

        
    }

    
}