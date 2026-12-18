public class Inbuildmethods 
{
    //to char Array()
    //convert String into array
    //need: As Strings are immutable we were in need of convert to char array
    // syntax : char[] arr = str.tocharacterArray();
    public static  void demoToCharArray()
    {
        String name = "Algo";

        char[] arr = name.toCharArray();

        System.out.println("original : "+ name);
        System.out.println("char array :");

        for (char ch : arr)
        {
            System.out.print(ch+" ");
            
        }

        System.out.println();
    }

    //equals() -- compares two Strings exactcly 
    // actualy equals compare the contents
    // syntax : str1.equals(str2) --str1 = java , str2 = Java
    // equals see even case sensitive letters too
    public static void demoequals()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equals(str2));
        System.out.println(str1.equals(str3));
    }

    //equalsignoreCase()-- compares two string but wont consider case sensitive letters
    //Upper case and lower case letter are treated AS equals
    // sysntax : str1.equalsignoreCase(str2);
    public static void demoEqualsignoreCase()
    {
        String str1 = "Java";
        String str2 = "Java";
        String str3 = "java";

        System.out.println(str1.equalsIgnoreCase(str2));
        System.out.println(str1.equalsIgnoreCase(str3));

    }

    //compareTO -- compare strings lexicographycally
    //return :0 -- if strings are equal
    //<0 -- if first String comes bfr SEcond
    // >0 -- if first string comes after second
    //comparison is baed on unicode values
    // syntax : str1.compareTo(str2)

    public  static void demoCompareTo()
    {
        String str1 = "Apple";
        String str2 = "Banana";
        String str3 = "Apple";
        String str4 = "App";

        System.out.println(str1.compareTo(str2));
        System.out.println(str1.compareTo(str3));
        System.out.println(str1.compareTo(str4));
        System.out.println(str2.compareTo(str1));

        System.out.println();


    }

    //compareToignorcase()
    public static void compareToignoreCase()
    {
        String str1 = "Apple";
        String str2 = "Python";
        String str3 = "apple";
        String str4 = "App";

        System.out.println(str1.compareToIgnoreCase(str2));
        System.out.println(str1.compareToIgnoreCase(str3));
        System.out.println(str1.compareToIgnoreCase(str4));
        System.out.println(str2.compareToIgnoreCase(str1));

        System.out.println();
    }

    //contains() -- check if the String contains another String
    //Return type : boolean
    //used in Search , check domain name , validation
    //syntax : string.contains("text")
    public static void demoContains()
    {
        String demo = "Java python cpp";

        System.out.println(demo.contains("python"));
        System.out.println(demo.contains("jagga"));
    }

    //trim()-- removes leading spaces and trailing spacess only
    //does not remove spaces between words
    // return type : string
    //used : user input, reading file,database values
    public static void demoTrim()
    {
        String demo = "    java is powerful    ";
        System.out.println(demo.trim());
    }

    //spilt() -- breaks a string into pieces(Sperator is removed)
    //return type : string[]
    //used : CSV Files, sentences, names, Tokenization
    public static void demoSplit()
    {
        String str = "java python c cpp";

        String words[] = str.split(" "); 
        
        for (String string : words)
        {
            System.out.print(string);           
        }
        System.out.println();
    }

    //substring(Begin Index)-- returns characters from beigin index till end
    public static void demoSubstring()
    {
        String str = "programming";

        System.out.println(str.substring(3));

    }
    
    //substring(begin,end) -- returns characters within the range
    public static void demoSubstringstartandend()
    {
        String str = "programming";

        System.out.println(str.substring(3,7));

    }

    //indexOf() -- returns first Occurance if found ,ifnot then returns-1
    //used : search, parsing,validation
    public static void demoIndexOf()
    {
        String str = "programming";

        System.out.println(str.indexOf('g'));

    }
    
    //other indexOF methods -- explaore
    //lastIndex -- all


    //valueOf() -- converts primitive data into string
    //Overloaded method
    // int , double,float,long,booolean,char etc
    //used : concatination , display file writing
    public static void demovalueOf()
    {
        int number = 100;

        String str = String.valueOf(number);
        System.out.println(str);

    }

    //matches() -- regular expression:
    //dot -- everthing except newline,only single chars
    // dot contains - letters , special characters, etc  except new line
    public static void demomatches()
    {
        String str = "a";
        //String str = "ab";
        System.out.println(str.matches(""));
    } 

    //Concat()
    public static void demoConcat()
    {
        String s1 = "java";
        String s2 = "proramming";

        System.out.println(s1.concat(" ").concat(s2));
    }

    //join
    public static void demojoin()
    {
        String s1 = "java";
        String s2 = "proramming";
        String s3 = "python";
        String s4 = "coding";

        System.out.println(String.join(" ",s1,s2,s3,s4));

    }

    //Startswith
    public static void demoStartswith()
    {
        String s1 = "java programming";

        System.out.println(s1.startsWith("java"));
        System.out.println(s1.startsWith("programming"));
    }

    //Endswith
    public static void demoEndswith()
    {
        String s1 = "java programming";
        
        System.out.println(s1.endsWith("java"));
        System.out.println(s1.endsWith("programming"));
    }
    public static void main(String[] args)
    {
        demoToCharArray();
        demoequals();
        demoEqualsignoreCase();
        demoCompareTo();
        compareToignoreCase();
        demoContains();
        demoTrim();
        demoSplit();
        demoSubstring();
        demoSubstringstartandend();
        demoIndexOf();
        demovalueOf();
        demomatches();
        demoConcat();
        demojoin();
        demoStartswith();
        demoEndswith();
        
    }
    
}
