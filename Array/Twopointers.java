public class Twopointers 
{   
    
    void startFromstartandendmovetocentre(int number[])
    {
        int left = number[0];
        int right= number.length;

        while(left<=right)
        {
            if(left==right)
            {
                System.out.println(left);
            }
            else
            {
                System.out.println(left+"-->"+right);
            }
            left++;
            right--;
        }
        
    }
    

    void startfromcenterandmoveaway(int number[])
    {

        System.out.println("\n\n");
        int left ;
        int right ; 

        if(number.length % 2 == 0)
        {
            left = number.length/2 -1;//3rd index
            right = number.length/2;// 4th index
        }
        //odd length
        else
        {
            left = number.length/2;
            right=left;
        }
        while(left>=0 && right<number.length)
        {
            if(left==right)
            {
                System.out.println(number[left]);
            }
            else
            {
                System.out.println(number[left]+"-->"+number[right]);
            }
            right++;
            left--;
        }
            
    }

    public static void main(String[] args) 
    {
        Twopointers obj = new Twopointers();
        int number[] = {1,2,3,4,5,6,7,8,9};

        obj.startfromcenterandmoveaway(number);
        
        obj.startFromstartandendmovetocentre(number);
    }
    
}
