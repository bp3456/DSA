public class Stockmarket 
{
    public static int getmaxprofit(int dailystockprice[])
    {
        int maxprofit = 0;
        int currentprofit = 0;

        if(dailystockprice == null)
        {
            return maxprofit;
        }

        if(dailystockprice.length ==1)
        {
            return maxprofit;
        }

        for(int buy=0; buy<dailystockprice.length; buy++)
        {
            
            int buyprice = dailystockprice[buy]; 
            for(int sell=buy+1; sell<dailystockprice.length; sell++)
            {
                currentprofit = dailystockprice[sell]-buyprice;
                if(currentprofit > maxprofit)
                {
                    maxprofit = currentprofit;
                    System.out.println("buying price = "+buyprice+" selling price = "+dailystockprice[sell]+" Maximum profit is = "+maxprofit);
                }
            }
        }
        return maxprofit;
    }

    public static int maxProfitOptimized(int dailystockprice[])
    {
        int maxprofit = 0;
        int currentprofit = 0;

        if(dailystockprice == null)
            return maxprofit;

        int minbuyprice = dailystockprice[0];
        

        if(dailystockprice.length ==1)
        {
            return maxprofit;
        }

        for(int sell=1; sell<dailystockprice.length; sell++)
        {
            if(dailystockprice[sell]<minbuyprice)
            {
                minbuyprice = dailystockprice[sell];
            }

            currentprofit = dailystockprice[sell]-minbuyprice;

            if(currentprofit>maxprofit)
            {
                maxprofit = currentprofit;
                System.out.println("buying price = "+minbuyprice+" selling price = "+dailystockprice[sell]+" Maximum profit is = "+maxprofit);
            }
        }

        return maxprofit;
    }
    public static void main(String[] args) 
    {
        int dailystockprice[] = {10,11,7,13,15,6,8,5,14,19};
        
        //System.out.println("max profit : "+getmaxprofit(dailystockprice));

        System.out.println("max profit is : "+maxProfitOptimized(dailystockprice));
    }


    
}
