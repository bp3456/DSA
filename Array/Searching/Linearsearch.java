package Searching;

import java.util.Scanner;

public class Linearsearch 
{
    
    // public static  void linearSearch(int array[] , int key)
    // {
    //     boolean found = false ;
    //     for(int i = 0; i<array.length; i++)
    //     {
    //         if(key == array[i])
    //         {
    //             System.out.println("Element found at index : "+i);
    //             found = true;
    //             break;
    //         } 
            
    //         if (found!=true)
    //         {
    //             System.out.println("Element not found");
    //         }
    //     }
    // }


    public  static  void printlinear(int array[],int key)
    {
        for(int i = 0; i<=array.length; i++)
        {
            
            if(array.length==0)
            {
                System.out.println("Array is empty");
            }

            else if(array[i]==key)
            {
                System.out.println("elemnet found in index : "+i);
                break;
            }
            else
            {
                System.out.println("element not found");
            }
            


        }
    }

    public static void main(String[] args) 
    {
        int array[] = {10,20,30,40,50};

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the key element");
        int key = sc.nextInt();

        //linearSearch(array,key);

        printlinear(array, key);

        sc.close();
    }
}
