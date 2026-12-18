package Recursion;

public class Recursion1 
{
    // public static void fun(int n)
    // {
    //     if(n > 0)
    //     {
    //     System.out.println(n);//3

    //     fun(n-1);//2

    //     }
    // }

    public static void fun1(int n)
    {
        
        if(n > 0)
        {

        fun1(n-1);
        System.out.println(n);

        }
    }

    public static void main(String[] args) 
    {
        // fun(3);
        fun1(3);
    }

    
}