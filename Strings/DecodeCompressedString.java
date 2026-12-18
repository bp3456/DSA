//Decode compressed string
// input : a3b2c4
// output : aaabbcccc
//use  : String Builder + Parsing
// Tc :
// SC : 
public class DecodeCompressedString 
{
    public static void main(String[] args) 
    {
        testdecodecompressedString("a12b20");
        testdecodecompressedString("x1y5");
        testdecodecompressedString("m2n3");
    }

    //test method
    public static void testdecodecompressedString(String input)
    {
        System.out.println("input : "+input);
        System.out.println("output : "+decode(input));
    }

    //logic
    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder();

        for(int i = 0; i<input.length(); )
        {
            //read chars
            char currentCharacter = input.charAt(i++);
            int count = 0;

            //read number
            while (i<input.length() && Character.isDigit(input.charAt(i))) 
            {
                count = count*10+input.charAt(i) - '0';
                i++;
            }
            //input number = '3' - '0' = 3
            //input number = 51 - 48 = 3

            //append
            for(int j = 1; j<=count; j++)
            {
                answer.append(currentCharacter);
            }
        }
        return answer.toString();

    }

    // public static String decode1(String input)
    // {
    //     StringBuilder answer = new StringBuilder();

    //     for(int i = 0; i<input.length(); i=i+2)
    //     {
    //         //read chars
    //         char currentCharacter = input.charAt(i);

    //         //read number

    //         int number = input.charAt(i+1) - '0';//parsing -- convert onr formate to another
    //         //input number = '3' - '0' = 3
    //         //input number = 51 - 48 = 3

    //         //append
    //         for(int count = 1; count<=number; count++)
    //         {
    //             answer.append(currentCharacter);
    //         }
    //     }
    //     return answer.toString();

    // }

    
}
