//problem leetcode --125
//Approch 2 : build clean String using String builder
// whats New : Avoid Crating multiple String objects while cleaning
// Time complexity : O(n)
//Space complexity : O(n)
public class Ispalindrome2 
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

    //Test one String
    public static void testpalindrome(String input)
    {
        boolean answer = ispalindrome(input);

        System.out.println("input : "+input);
        System.out.println("output : "+answer);
    }

    //logic part 
    public static boolean ispalindrome(String input)
    {
        //step 1 : convert to lower case
        input = input.toLowerCase();

        //step 2 -- use string builder and append , dont use extra String object for cleaned result
        StringBuilder cleaned = new StringBuilder();

        for(int i=0; i<input.length(); i++)
        {
            char charcter  = input.charAt(i);

            if(Character.isLetterOrDigit(charcter))
            {
                cleaned.append(charcter);
            }
        }

        //reverse
        StringBuilder reversebuilder = new StringBuilder(cleaned);
        reversebuilder.reverse();

        //compare both Strings
        return cleaned.toString().equals(reversebuilder.toString());
    }
    
}
