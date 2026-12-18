public class Traverse 
{
    public void printReverseArray(int number[])
    {
        System.out.println("Reverse of array");
        for(int i =number.length-1;  i>=0; i--)//right to left
        {
            System.out.print(number[i]+" ");
        }
       
    }
    

    void printIndexANdValue(int number[])
    {   
         System.out.println("\n\nPrint Index and value Method");
        for(int i = 0; i<number.length; i++)//left to right
        {
            System.out.println("Index :"+i+" "+"value :"+number[i]);            
        }
    }

    void firstHAlf(int number[])
    {   
        System.out.println("\n\nPrint first half of the array");
        for(int i = 0; i<number.length/2; i++)
        //for(int i = 0; i<=number.length-1; i++)
        {
            System.out.println("Half array :"+number[i]);
        }
    }

    //second half is task
    void secondHalf(int number[])
    {
        System.out.println("\n\nPrint Seconf half of the Array");
        for(int i=number.length/2; i<number.length; i++)
        {
            System.out.println(number[i]+" ");
        }
    }

    void alternateFromstart(int number[])
    {
        System.out.println("\n\nEverey alternate number");
        for(int i = 1; i<number.length; i+=2)
        {
            System.out.println(number[i]);
        }
    }

    void alternateFromEnd(int number[])
    {
        System.out.println("\n\nEvery alternate from end");
        for(int i=number.length-2; i>=0; i-=2)
        {
            System.out.println(number[i]+" ");
        }
    }

    void printEvenIndexvalues(int number[])
    {
        System.out.println("\n\nPritn even index values");
        for(int i= 0; i<number.length; i++)
        {
            if(i%2==0)//index Even idre madu
            {
                System.out.println(number[i]+" ");
            }
        }
    }

     void printOddIndexvalues(int number[])
    {
        System.out.println("\n\nPrint odd index values");
        for(int i= 0; i<number.length; i++)
        {
            if(i%2 != 0)//index Odd idre print madu
            {
                System.out.println(number[i]+" ");
            }
        }
    }

    void printGreaterthanGiven(int number[],int num)
    {
        System.out.println("\n\nPrint Greater than Given");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]>num)
            {
                System.out.println(number[i]);
            }
        }
    }

    //lessthan 40 homw work
    void printlessthanGIven(int number[], int num)
    {
        System.out.println("\n\nPrint less than Given");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]<num)
            {
                System.out.println(number[i]);
            }
        }
    }

    void betweengivenelemnets(int number[],int range1,int range2)
    {
        System.out.println("\n\nBetween the given elements");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]>range1 && number[i]<range2)
            {
                System.out.println(number[i]);
            }
        }

    }

      void divisibleBynumber(int number[],int num)
    {
        System.out.println("\n\nDivisible by given number");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]%num == 0)
            {
                System.out.println(number[i]);
            }
        }

    }
    //multltipule of 20 print
    void miltipleOfGivennumber(int number[],int num)
    {
        System.out.println("\n\nmultiple of given number");
        for(int i=0; i<number.length; i++)
        {  
            System.out.println(number[i]*num);   
        }
    }
    
    //even idre print
    void evenvaluesingivenarray(int number[])
    {
        System.out.println("\n\nEven valies in given array");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]%2==0)
            {
                System.out.println(number[i]+" ");
            }
        }
    }
    //odd idre print
     void oddvaluesingivenarray(int number[])
    {
        System.out.println("\n\nOdd values in given array");
        for(int i=0; i<number.length; i++)
        {
            if(number[i]%2 != 0)
            {
                System.out.println(number[i]+" ");
            }
        }
    }


    public static void main(String[] args) 
    {
        Traverse obj = new Traverse();

        int number[] = {10,20,30,40};

        obj.printReverseArray(number);

        obj.printIndexANdValue(number);

        obj.firstHAlf(number);

        obj.secondHalf(number);
        
        obj.alternateFromstart(number);

        obj.alternateFromEnd(number);
        
        obj.printEvenIndexvalues(number);

        obj.printOddIndexvalues(number);

        obj.printGreaterthanGiven(number,10);
        
        obj.printlessthanGIven(number, 40);

        obj.betweengivenelemnets(number,10,40 );

        obj.divisibleBynumber(number,20);

        obj.printlessthanGIven(number, 40);

        obj.miltipleOfGivennumber(number, 20);

        obj.evenvaluesingivenarray(number);

        obj.oddvaluesingivenarray(number);


    }
    
}
