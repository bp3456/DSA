import java.util.Arrays;

public class Recurssion 
{
    public static void recursivePrint(int count)
    {
        if(count==0)
         return ;
        System.out.println("Recursion count = "+count);
        recursivePrint(count-1);
        System.out.println("Recursion count = "+count);
        recursivePrint(count-1);

        
    }

    public static int stepwaysWithMemorization(int n,int memo[])
    {
        if(n<=1)
        {
            return n;
        }

        int oneprev = stepwaysWithMemorization(n-1,memo);
        int twoprev = stepwaysWithMemorization(n-2,memo);
        int total = oneprev+twoprev;

        memo[n] = total;

        return total;
    }

    //fibbanchi number
    public static int fibnumberWithMemorization(int n, int memo[])
    {
        System.out.println("value of n = "+n);;
        if(n<=1)
        {
            return n;
        }

        if(memo[n] != -1)
        {
            return memo[n];
        }

        int oneprev = fibnumberWithMemorization(n-1,memo);
        System.out.println("returning back afetr First recursive call n = "+n);
        int twoprev = fibnumberWithMemorization(n-2,memo);
        System.out.println("returning back afetr SEcond recursive call n = "+n);
        int sum = oneprev+twoprev;
        memo[n]=sum;

        System.out.println("prev : "+oneprev+" + two prev :"+twoprev+" = "+sum);
        return sum ;
    }
    public static void main(String[] args) 
    {
        int size = 5;
        int memo[] = new int[size+1];

        Arrays.fill(memo, -1);
        // int count = 5;
        // recursivePrint(count); 

        
        int result = fibnumberWithMemorization(5,memo);
        System.out.println(result);

        int n = 5;
        System.out.println(stepwaysWithMemorization(n,memo));
    }
    
}
