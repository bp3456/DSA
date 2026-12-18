public class Jaggedarray 
{
    public static void multiplicationOfMatrix(int A[][] ,int B[][])
    {
        int Newmatrix[][] = new int[A.length][B[0].length];

        for(int i=0; i<A.length; i++)
        {
            for(int j=0; j<B[0].length; j++)
            {
                for(int k=0; k<A[i].length; k++)
                {
                    Newmatrix[i][j] += A[i][k] * B[k][j];
                }    
            }
             
        }
        
        //Printing new matrix
        for(int i=0; i<Newmatrix.length; i++)
        {
            for(int j=0; j<Newmatrix[i].length; j++)
            {
                System.out.print(Newmatrix[i][j]+" ");
            }
            System.out.println();
        }
        

    }
    public static void main(String[] args) 
    {
        int A[][] = {{3,5,9},{7,6,2},{4,8,1}};
        int B[][] = {{1,0,0},{0,1,0},{0,0,1}};

        multiplicationOfMatrix(A, B);
        
    }

    
}