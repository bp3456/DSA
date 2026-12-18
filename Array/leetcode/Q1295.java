package leetcode;

public class Q1295 
{
    public int findnumbers(int num[])
    {
        
        
        int evencount = 0;
        for(int i=0; i<num.length; i++)
        {
           int number=num[i];
           int digitcount = 0;
           
           while (number>0)
           {
            digitcount++;
            number = number/10;
           }

           if(digitcount%2==0)
           {
             evencount++;
           }

        }

        return evencount;
    }
    public static void main(String[] args) 
    {
        Q1295 obj = new Q1295();
        int num[]={111,2321,2,3512,2};
        int count = obj.findnumbers(num);

        System.out.println(count);
    }
    
}
