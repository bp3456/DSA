//problem : leetcode 125 -- valid palindrome
//Approach 1 : Reverse String
//class used : String Builder
//Reason : less objects and there is direct method to revesre in string builder
// Time complexity : O(n)
//Space complexity : O(n)

public class Ispalindrome 
{
    public static void main(String[] args) 
    {
        testpalindrome("Madam");
        testpalindrome("madam");
        testpalindrome("12321");
        testpalindrome("hello");
        testpalindrome("A man, a plan, a canal : Panama");
        testpalindrome("race a car");
        testpalindrome("A1@1");
   
    }

    //test one String
    public static void testpalindrome(String input)
    {
        boolean answer = ispalindrome(input);//yes or no

        System.out.println("input : "+input);// madam
        System.out.println("output : "+answer);//true

    }

    //logic part - return true if plalindrome
    public static boolean ispalindrome(String input)//Madam
    {
        //step 1 -- convert everything to lower case
        input = input.toLowerCase(); // converted to lower case

        //step 2 -- keep only letter and digits
        //ignore - spaces ,commas, full stop, colon etc
        
        String cleaned = ""; 
        for(int i = 0; i<input.length(); i++)
        {
            char currentcharacter = input.charAt(i);//A

            if(Character.isLetterOrDigit(currentcharacter)) //Character is class that has isletterordigit
            {
                cleaned = cleaned+currentcharacter; //cleaned = "A"
            }
        }

        //reverse
        StringBuilder builder = new StringBuilder(cleaned);
        String reversed = builder.reverse().toString();

        //compare
        return cleaned.equals(reversed);

    }

    
}
