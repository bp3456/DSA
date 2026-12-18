public class problems2 
{
    //count vowels
    public static void countOfVowels()
    {
        char temp[] = {'B','h','a','r','a','t','h'};

        int Vowelcount = 0;
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i] == 'A' || temp[i] == 'E' || temp[i] == 'I' || temp[i] == 'O' || temp[i] == 'U' ||
               temp[i] == 'a' || temp[i] == 'e' || temp[i] == 'i' || temp[i] == 'o' || temp[i] == 'u')
              
            {
                Vowelcount++;

            }
        }

        System.out.println("Vowelcount is : "+Vowelcount);

    }
    
    //vowel count in a string
    public static void countOfVowelsInString()
    {
        String temp = "Bharath";

        int Vowelcount = 0;
        for(int i=0; i<temp.length(); i++)
        {
            char ch = temp.charAt(i);
            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
               ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
              
            {
                Vowelcount++;

            }
        }

        System.out.println("Vowelcount is : "+Vowelcount);

    }

    //count upper case letter
    public static void countOfUpperCaseLetter()
    {
        char temp[] = {'B','h','a','r','a','t','h'};

        int UpperCaseCount = 0;
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i]>='A' && temp[i]<='Z')
            {
                UpperCaseCount++;
            }
        }

        System.out.println("UpperCaseCount is : "+UpperCaseCount);

    }

    public static void countOfLowerCaseLetter()
    {
        char temp[] = {'B','h','a','r','a','t','h'};

        int LowerCaseCount = 0;
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i]>='a' && temp[i]<='z')
            {
                LowerCaseCount++;
            }
        }

        System.out.println("LowerCaseCount is : "+LowerCaseCount);

    }

    //for Strings
     public static void countOfLowerCaseLetterInString()
    {
        String name = "Bharath";

        int LowerCaseCount = 0;
        for(int i=0; i<name.length(); i++)
        {
            char ch = name.charAt(i);
            if(ch>='a' && ch<='z')
            {
                LowerCaseCount++;
            }
        }

        System.out.println("LowerCaseCount is : "+LowerCaseCount);

    }
    
    //for Strings
     public static void countOfUpperCaseLetterInString()
    {
        String name = "Bharath";

        int UpperCaseCount = 0;
        for(int i=0; i<name.length(); i++)
        {
            char ch = name.charAt(i);
            if(ch>='A' && ch<='Z')
            {
                UpperCaseCount++;
            }
        }

        System.out.println("LowerCaseCount is : "+UpperCaseCount);

    }

    // counting a digits in the string
    public static void countDigitsInTheString()
    {
        char temp[] = {'B','1','h','a','2','r','a','5','t','h'};

        int digitCount = 0;
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i]>='0' && temp[i]<='9')
            {
                digitCount++;
            }
            
        }
        System.out.println("digitCount is : "+ digitCount);
    }

    //count Special Charater
    public static void CountSpecialCharater()
    {
        String temp = "B@$hara*%&th";

        int SpecialCharacterCount = 0;
        for(int i=0; i<temp.length(); i++)
        {
            char ch = temp.charAt(i);
            if((ch >= 'A' && ch <= 'Z')||
               (ch >= 'a' && ch <= 'z')||
               (ch >= '0' && ch <= '9')
              )
            {
                continue;
            }
            else
            {
                SpecialCharacterCount++;
            }
        }
        System.out.println("SpecialCharacterCount is : "+  SpecialCharacterCount);
    }

    //Search O in a String
    public static void searchChar()
    {
        char temp[] = {'b','h','a','r','o'};

        char key = 'o';
        boolean found = false;
        for(int i=0; i<temp.length; i++)
        {
            if(key == temp[i])
            {
                found = true;
                break;
            }

        }

        if(found)
        {
            System.out.println(key + "  found");
        }
        else
        {
            System.out.println(key + "  not found");
        }
    }

    //count of the char
    public static void CountChar()
    {
        char temp[] = {'b','h','a','r','o'};

        char key = 'o';
        int count = 0;
        for(int i=0; i<temp.length; i++)
        {
            if(key == temp[i])
            {
                count++;
            }

        }

        System.out.println("count of "+key+" is "+ count);
    }

    //find largest
    public static void foundLargest()
    {
        char temp[] = {'A','B','C','D','F','t'};
        char largest = temp[0];
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i]>largest)
            {
                largest = temp[i];
            }
        }
        System.out.println("largest is : "+largest);
    }

    //find Smallest
    public static void foundSmallest()
    {
        char temp[] = {'A','B','C','D','F',};
        char  Smallest = temp[0];
        for(int i=0; i<temp.length; i++)
        {
            if(temp[i]<Smallest)
            {
                Smallest = temp[i];
            }
        }
        System.out.println("Smallest is : "+Smallest);
    }

    //find largest for String
    public static void foundLargestInString()
    {
        String temp = "Bharath";
        char largest = temp.charAt(0);
        for(int i=0; i<temp.length(); i++)
        {
            if(temp.charAt(i)>largest)
            {
                largest = temp.charAt(i);
            }
        }
        System.out.println("largest is : "+largest);
    }

    //replace Vowels with '*'
    public static void replacingVowelsWithStar()
    {
        char temp[] = {'A','B','C','O','u','D','F',};

        for(int i=0; i<temp.length; i++)
        {
            char ch = temp[i];
            if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U' ||
               ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
            {
                ch = '*';
                temp[i] = ch;
            }
        }
        System.out.println(temp);
    }

    //reverse character array
    public static void reverseCharacterArray()
    {
        char arr[] = {'j','a','v','a'};
        int left = 0;
        int right = arr.length-1;

        while (left <= right) 
        {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;    
        }

        System.out.println("after swaping");

        for (char ch : arr) 
        {
            System.out.print(ch);
            
        }
    }
    
    //reverse string
    public static void reverseString()
    {
        String name = "Bharath";

        String temp = "";

        for(int i=name.length()-1; i>=0; i--)
        {
            
            temp = temp+name.charAt(i);

        }

        System.out.println("After concatination : " + temp);
    }

    //length of last word leetcode 58
    public static void lengthOflastword()
    {
        String Sentence = "Hello World";
        int count = 0;
        int i = Sentence.length()-1;

        //igone trailing space
        while (i>=0 && Sentence.charAt(i) == ' ' )
        {
            i--;
        }

        //count words
        while(i>=0 && Sentence.charAt(i) != ' ')
        {
            count++;
            i--;
        }

        System.out.println("Count : "+count);
    }

    // reverse words in String leetcode 557
    public static void reverseWordInchar()
    {
       char Sentence[] = {'l','e','t','\'','s',' ','c','o','d','e'};

       int  start  = 0;

       for(int end=0; end<Sentence.length; end++)
       {
            if(end ==  Sentence.length-1 || Sentence[end]== ' ' )
            {
                int left = start;
                int right = end -1;

                while (left <= right)
                {
                    char temp = Sentence[left];
                    Sentence[left] = Sentence[right];
                    Sentence[right] = temp;

                    left++;
                    right--;
                }

                start = end+1;
            }

       }

       System.out.println("After : ");

       for (char ch : Sentence)
       {
        System.out.print(ch);
       }

       
    }

    //leetcode 2114 -- Maxumum number of words
    public static void maximiumword()
    {
        String sentence[] = {"i love java","java is very easy","i love DSA"};
        int max =0;

        for(int i= 0; i<sentence.length; i++)
        {
            int word =1;//minimum one word is their if their is sentence

            for(int j=0; j<sentence[i].length(); j++)
            {
                if(sentence[i].charAt(j) == ' ') //checking the space as a char to count words
                {
                    word++;
                }
   
            }
            
            if(word > max)// comparing maximum with word 
            {
                max = word;
            }


        }
        System.out.println();
        System.out.println("maximum word : "+max);
    }

    public static void main(String[] args) 
    {
        countOfVowels();
        countOfVowelsInString();
        countOfUpperCaseLetter();
        countOfLowerCaseLetter();
        countOfLowerCaseLetterInString();
        countOfUpperCaseLetterInString();
        countDigitsInTheString();
        CountSpecialCharater();
        searchChar();
        CountChar();
        foundLargest();
        foundSmallest();
        foundLargestInString();
        replacingVowelsWithStar();
        reverseCharacterArray();
        reverseString();
        lengthOflastword();
        reverseWordInchar();
        maximiumword();
    }
    
}
