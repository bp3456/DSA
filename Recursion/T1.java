package Recursion;

public class T1 
{
    static int count = 0;//class variable --> this variable belongs to class

    public static void  countCalls(int n)
    {
        count++;
        {
            if(n==0)
            {
                return ;
            }

            countCalls(n-1);
        }
    }

    public static void main(String[] args) 
    {
        countCalls(5);
        System.out.println("Function calls : "+count);
    }
    
}
