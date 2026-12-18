// problem : leetcode 125
//Approch 3 : use String and Two pointers
// two pointers because only traversal is required
// Tc : O(n)
//space : O(1)

public class Ispalindrome3 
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

    //Test on String 
    public static void testpalindrome(String input)
    {
        boolean answer = ispalindrome(input);

        System.out.println("input : "+input);
        System.out.println("output : "+answer);
    }

    //logic one String
    public static boolean ispalindrome(String input)
    {
        input = input.toLowerCase();

        int left = 0;
        int right = input.length()-1;

        while (left<right) 
        {
            //ignore speacial chars from left
            while (left<right && !Character.isLetterOrDigit(input.charAt(left))) 
            {
                left++;   
            }
            //ignore speacial chars from right
            while (left<right && !Character.isLetterOrDigit(input.charAt(right))) 
            {
                right--;    
            }

            //compare characters
            if(input.charAt(left) != (input.charAt(right)))
            {
                return false;
            }

            //move both
            left++;
            right--;
        }
        return true;
    
    }   
    
}
