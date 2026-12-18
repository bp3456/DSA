public class Arrayproblem 
{
    public static void printArrayElements(int arr[])
    {
        System.out.println("\n");
        if(arr==null)
        {
            return ;
        }
        for(int i =0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }

        System.out.println();
    }


    //write a function which finds the sum of nums ending with 4 from an integer array
    public static int getSumofNumberEndingwithDigit(int num[],int digit)
    {
        int sum = 0;
        for(int i = 0; i<num.length; i++)
        {
            if(num[i]%10 == digit)
            {
                sum = sum+num[i];
            }
        }
        return sum;
    }

    /*  you are given a sorted integer array with duplicate element update the array 
        in place such that it a only unique element */
    public static void getuniqueElementsfromArray(int arr[])
    {
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j<arr.length; j++)
            {
                if(i!=j && arr[i]==arr[j])
                {
                    arr[j]= 0;
                }
            }
        }
        printArrayElements(arr);
    }
    //or
    public static void getuniqueElementsfromArray1(int arr[])
    {
        int readindex = 1;
        int wrightindex = 0;

        if(arr==null)
        {
            return ;
        }
        if(arr.length<=1)
        {
            return ;
        }
        
        for(    ; readindex<arr.length-1; readindex++)
        {
            if(arr[readindex]==arr[readindex-1])
            {
                continue;
            }
            else
            {
                arr[wrightindex] = arr[readindex-1];
                wrightindex++;
            }
        }
        // add the last index directly to array no need of comparision
        arr[wrightindex]=arr[arr.length-1];
        wrightindex++;

        if(wrightindex == 0)
        {
            arr[wrightindex]= arr[0];
            wrightindex++;
        }
        while(wrightindex < arr.length)
        {
            arr[wrightindex]= 0;
            wrightindex++;
        }

        
        return ;
    }


    public static void getUniqueElementsFromArray(int arr[])
    {
        int k = 0;

        for(int i=0; i<arr.length; i++)
        {
            int j=0;
            while (j<arr.length) 
            {
                
                if(i!=j && arr[i]==arr[j])
                {
                    break;
                }   
                j++;    
            }

            if(arr[i]!=arr[j])
            {
                arr[k]=arr[i];
                k++;
            }
            
        }

        for(int i=0; i<k; i++)
        {
            System.out.print(arr[i]+" ");
        }

    }

    public static void main(String[] args) 
    {
        int num[] = {1,24,14,4,0,34};
        

        int sumOfArray = getSumofNumberEndingwithDigit(num, 4);
        
        System.out.println(sumOfArray);

        /**************************************************************/
        int arr[] = {1,2,2,3,4,4,5,6,6,7,8,8};
        //int arr[] = {1,1,1,1,1,1,1,1,1};
        //int arr[] = null;
        //int arr[] = {1};
        getuniqueElementsfromArray(arr);

        /**************************************************************/
        getuniqueElementsfromArray1(arr);
        printArrayElements(arr);

        getUniqueElementsFromArray(arr);


    }

    
}