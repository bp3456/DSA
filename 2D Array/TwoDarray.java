public class TwoDarray 
{
    public static void printMatrix(int arr[][])
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[0].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    // print address of the matrix
    public static void printMatrixaddress(int arr[][])
    {
        System.out.println(arr);
    }

    //Print row address
    public static void printRowaddress(int arr[][])
    {
        for(int i = 0; i<arr.length; i++)
        {
        System.out.println("row "+i+" Address : "+arr[i]);
        }
    }

    //print row count
    public static void printRowcount(int arr[][])
    {
        System.out.println("Count of row is : "+ arr.length);
    }

    //print column count
    public static void printColumncount(int arr[][])
    {
        System.out.println("Count of Column is : "+arr[0].length);
    }

    //Print column address
    public static void printcolumnaddress(int arr[][])
    {
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j<arr[i].length; j++)
            {
                System.out.print("column "+j+" Address : "+arr[j]+" ");
            }
            System.out.println();
        }
    }

    //Print first row
    public static void printFirstRow(int arr[][])
    {
        
         for(int j = 0; j<arr[0].length; j++)
        {
            System.out.print(arr[0][j]+" ");
        }
        System.out.println();
            
        
    }

    //Print last row
    public static void printLastRow(int arr[][])
    {
        
        for(int j = 0; j<arr[arr.length-1].length; j++)
        {
            System.out.print(arr[arr.length-1][j]+" ");
        }
        System.out.println(); 
        
    }

    //Print First Column
    public static void printFirstColumn(int arr[][]) 
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.println(arr[i][0]+" ");
        }
        System.out.println();
    }

    //Print Last Column
    public static void printLastColumn(int arr[][])
    {
        for(int i = 0; i<arr.length; i++)
        {
            System.out.println(arr[i][arr[i].length-1]+" ");
        }
        System.out.println();
    }

    // print diagnol element
    public static void printdiagnolelement(int arr[][])
    {
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j<arr[i].length; j++)
            {
                if(i==j)
                {
                System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }
    }

     // print Secondary diagnal
    public static void printSecondaryDiagnol(int arr[][])
    {
        int n = arr.length;
        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j<arr[i].length; j++)
            {
                if(i+j == n-1)
                {
                System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) 
    {
        int arr[][] = {{3,5,9},{7,6,2},{4,8,1}};

        System.out.println("\nMatrix");
        printMatrix(arr);

        System.out.println("\nPrint address of the Matrix");
        printMatrixaddress(arr);

        System.out.println("\nPrint row address");
        printRowaddress(arr);

        System.out.println("\nPrint column address");
        printcolumnaddress(arr);

        System.out.println("\nPrint Row count");
        printRowcount(arr);

        System.out.println("\nPrint Column count");
        printColumncount(arr);

        System.out.println("\nPrint First Row");
        printFirstRow(arr);

        System.out.println("\nPrint Last Row");
        printLastRow(arr);
         
        System.out.println("\nPrint Firt Column");
        printFirstColumn(arr);

        System.out.println("\nPrint Last Column");
        printLastColumn(arr);

        System.out.println("\nPrint diagnol Element");
        printdiagnolelement(arr);

        System.out.println("\nPrint Secondary Diagnol");
        printSecondaryDiagnol(arr);

    }
    
}
