public class Sum 
{

    public static void printArrayElements(int arr[][])
    {
        for(int i=0; i<arr.length;i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }

    public static int sumOfArray(int arr[][])
    {
        int sum = 0;
        for(int i =0; i<arr.length; i++)
        {
            for(int j =0; j<arr[i].length; j++)
            {
                sum = sum+arr[i][j];
            }
        }
        return sum;
    }

    //find Max element from Array
    public static int getMaxElement(int arr[][])
    {
        int Max = arr[0][0]; // Integer.Min_value

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(arr[i][j] > Max)
                {
                    Max = arr[i][j];
                }
            }
        }
        return Max;
    }

    //find Min element from Array
    public static int getMinElement(int arr[][])
    {
        int Min = arr[0][0]; // Integer.Max_value

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(arr[i][j] < Min)
                {
                    Min = arr[i][j];
                }
            }
        }
        return Min;
    }

    //Return Even Odd COunt from Array
    public static int[] getEvenOddCount(int arr[][])
    {
        int Oddcount = 0;
        int EvenCount = 0;

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(arr[i][j]%2 == 0)
                {
                    EvenCount += 1;                
                }
                else
                {
                    Oddcount += 1;
                }
            }
        }
        return new int[]{EvenCount,Oddcount};
    }

    public static boolean isKeypresent(int arr[][] ,int key)
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
               if(key == arr[i][j])
               {
                System.out.println("Element found at row : "+i+" column : "+j);
                    return true;
               }
            }
        }
        return false;
    }

    //print main diagnol sum
    public static int maindiagnalSum(int arr[][])
    {
        int sum = 0;

        for(int i=0; i<arr.length; i++)
        {
            sum += arr[i][i];
        }
        return sum;
    }

    //print Secondary Element 
    public static int secondarydiagnolsum(int arr[][])
    {
        int sum = 0;
        int n = arr.length;
        for(int i=0; i<arr.length; i++)
        {
            sum +=arr[i][n-1-i];
        }
        return sum;
    }

    //print bundary Elemnets of the 2D Array
    public static void printBoundaryElements(int arr1[][])
    {
        for(int i=0; i<arr1.length; i++)
        {
            for(int j=0; j<arr1[i].length; j++)
            {
                // // for Elements we want
                // if(i == 0 || i == arr1.length-1 ||
                //     j == 0 || j == arr1[i].length-1 
                // )
                // {
                //    System.out.print(arr1[i][j]+" ");
                // }
                // else
                // {
                //     System.out.print("  ");
                // }

                // for Elements we dont want
                if(i>0 && i<arr1.length-1 && j>0 && j < arr1[i].length-1)
                {
                    System.out.print("  ");
                }
                else
                {
                    System.out.print(arr1[i][j]+" ");
                }
            }
            System.out.println();
        }
        
    }

    //print Corner Elements
    public static void printCornerElements(int arr[][])
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(i==0 && j==0  || i == 0 && j == arr[i].length-1  || i == arr.length-1 && j ==0  || i==arr.length-1 && j== arr[i].length-1)
                {
                    System.out.print(arr[i][j]+" ");
                }
                else
                {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
    //transpose of new Array not in place
    public static void transposeOfMatrix(int arr[][])
    {
        int newMatrix[][] = new int[arr[0].length][arr.length];

        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[0].length; j++)
            {
                newMatrix[j][i] = arr[i][j];
            }
        } 
        //print transpose matrix
        System.out.println("print transpose ");
        for(int i=0; i<newMatrix.length;i++)
            {
                for(int j=0; j<newMatrix[i].length; j++)
                {
                    System.out.print(newMatrix[i][j]+" ");
                }
                System.out.println();
            }  
    }

    //print transepose matrix in place
    public static void inPlaceTransposeMatrix(int arr[][])
    {
        for(int i=0; i<arr.length; i++)
        {
            for(int j=0; j<arr[i].length; j++)
            {
                if(i<j)
                {
                    int temp = arr[i][j];
                    arr[i][j] = arr[j][i];
                    arr[j][i] = temp;
                }
            System.out.print(arr[i][j]+" ");
            }
        System.out.println();
        }

    }

    

    //Swap rows
    public static void rowSwap(int arr2[][])
    {
        for(int i=0; i<arr2.length; i++)
        {
            int temp[] = arr2[0];
            arr2[0] = arr2[arr2.length-1];
            arr2[arr2.length-1] = temp;

        }
        printArrayElements(arr2);
        
    }

    //Swap colums
    public static void columSwap(int arr2[][])
    {
        for(int i=0; i<arr2.length; i++)
        {
            for(int j=0; j<arr2[i].length; j++)
            {
                int temp = arr2[i][0];
                arr2[i][0] = arr2[i][arr2.length-1];
                arr2[i][arr2.length-1] = temp;

            }
        }
        printArrayElements(arr2);
        
    }

    

    
    public static void main(String[] args) 
    {
        int arr[][] = {{3,5,9},{7,6,2},{4,8,1}};

        

        int SumofArray = sumOfArray(arr);
        System.out.println("Sum of Array : "+SumofArray);

        int GetMax = getMaxElement(arr);
        System.out.println("Maximum Elemnt : "+GetMax);

        int GetMin = getMinElement(arr);
        System.out.println("Minimum Element : "+GetMin);

        int EvenOddcount[] = getEvenOddCount(arr);
        System.out.println("Even Count : "+EvenOddcount[0]+" And  Odd Count : "+EvenOddcount[1]);
        
        //int key = 8;
        int key = 10;
        boolean IsElementfound = isKeypresent(arr, key);
        System.out.println("Is key present : " +IsElementfound);

        int SumofMaindiagnol = maindiagnalSum(arr);
        System.out.println("Sum of main diagnol : "+SumofMaindiagnol);

        
        int SumofSecondarydiagnol = secondarydiagnolsum(arr);
        System.out.println("Sum of Secondary diagnol : "+SumofSecondarydiagnol);

        int arr1[][] = {{3,5,9,6},{4,2,3,5},{6,1,2,5}};
        System.out.println("Boundary Elements");
        printBoundaryElements(arr1);
     
        System.out.println("\n\nPrint Corner Elements");
        printCornerElements(arr);

        System.out.println();
        transposeOfMatrix(arr);

        System.out.println();
        inPlaceTransposeMatrix(arr);


        int arr2[][] = {{3,5,9},{7,6,2},{4,8,1}};
        System.out.println();
        rowSwap(arr2);
        
        System.out.println();
        columSwap(arr2);

        

    }

    
}