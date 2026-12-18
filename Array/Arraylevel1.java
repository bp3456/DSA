public class Arraylevel1
{
    //Method-1 : Print all element ---> Travesing an array
    void printelements(int arr[])
    {
        for(int i=0; i<arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
        
    //method -2: print First , middle and last --- index based access
    void printFirstMidLast(int arr[])
    {
        System.out.println("First : "+ arr[0]);
        System.out.println("Mid : "+ arr[arr.length/2]);
        System.out.println("Last : "+ arr[arr.length-1]);
        
    }

    //Method-3 : Print length of an array
    void printlength(int arr[])
    {
        System.out.println("Lenght and address");
        System.out.println(arr.length);
        System.out.println(arr);
    }

    //Method-4 : Modify third element--- update array
    void modifyArray(int arr[])
    {
        arr[2]= 100;
        System.out.println("after modifying");
        for(int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i]+" ");
        }
    }

    // method -5 : Demo of reference copy
    void referenceCopy(int arr[])
    {
        int copy[] = arr;
        System.out.println("Before");
        for(int i=0; i<arr.length; i++)
        {
            System.out.println(arr[i]);
        }
        copy[0] = 100;

        System.out.println("after");

        for(int i = 0; i<arr.length; i++)
        {
            System.out.println(arr[i]);
        }
    }

    // method - 6 : Different type of arrays
    void defferentTypeArrays(int numbers[],
                            double salaries[],
                            char grades[],
                            boolean status[],
                            String names[])
    {
        System.out.println("Integer array");
        
            for(int i=0 ; i<numbers.length; i++)
            {
                System.out.print(numbers[i]+" ");
            }
        // task : print rest of them as above
            System.out.println();

            for(int i=0 ; i<salaries.length; i++)
            {
                System.out.print(salaries[i]+" ");
            }

            System.out.println();
            for(int i=0 ; i<grades.length; i++)
            {
                System.out.print(grades[i]+" ");
            }

            System.out.println();
            for(int i=0 ; i<status.length; i++)
            {
                System.out.print(status[i]+" ");
            }

            System.out.println();
            for(int i=0 ; i<names.length; i++)
            {
                System.out.print(names[i]+" ");
            }
    }

    //method - 7 : empty array
    void emptyArray(int a[])
    {
        System.out.println("Length :"+a.length);
        for(int i = 0; i< a.length; i++)
        {
            System.out.println(a[i]);
        }
    }

    //Method - 8
    void  nullArray(int b[])
    {
        System.out.println("null");
        System.out.println(b);
    }
    public static void main(String[] args) 
    {
         Arraylevel1  obj = new Arraylevel1();

         int arr[] = {10,20,30,40,};

         //method--->1
         obj.printelements(arr);

         //method--->2
         obj.printFirstMidLast(arr);

         //method-->3
         obj.printlength(arr);

         //method-->4
         obj.modifyArray(arr);

         //method-->5
         obj.referenceCopy(arr);

         //method-->6
         int numbers[] = {11,12,13};
         double salaries[] = {25000,3500.75};
         char grades[] = {'A','B','c'};
         boolean status[] = {true,false,true};
         String names[] = {"Ram","Mohan","Latha"};
         obj.defferentTypeArrays(numbers,salaries,grades,status,names);

         //method-->7 Empty array
         int a[]={};
         obj.emptyArray(a);

         //Method 8 - Null Array
         int b[] = null;
         obj.nullArray(b);  



    }
 
    
}
