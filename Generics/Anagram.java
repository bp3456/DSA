import java.util.HashMap;

public class Anagram 
{
    public static void main(String[] args) 
    {
        String str1 = "ABCD";
        String str2 = "abcd";

        System.out.println(" is anagram "+ isAnagram(str1,str2));
        
    }
    
    static boolean isAnagram(String str1, String str2)
    {
        boolean result = true;
        if(str1 == null || str2 == null)
        {
            return false;
        }
        if(str1.length() != str2.length())
        {
            return false;
        }

        str1 = str1.toLowerCase();
        str2 = str2.toLowerCase();

        HashMap<Character , Integer> str1Map = new HashMap<Character , Integer>();

        for(int i=0; i<str1.length(); i++)
        {
            Character ch = str1.charAt(i);
            
            if(str1Map.containsKey(ch))
            {
                Integer currentcount = str1Map.get(ch);
                currentcount = currentcount+1;
                str1Map.put(ch, currentcount);
            }
            else
            {
                str1Map.put(str1.charAt(i), 1);
            }
        }

        for(int i = 0; i<str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
            else
            {
                //not an anagram
                result = false;
                break;
            }
        }
        if(result)
        {
            for (Character ch : str1Map.keySet()) 
            {
                if(str1Map.get(ch) != 0)
                {
                    result = false;
                    break;
                }   
            }
        }
        return result;
    }
}
