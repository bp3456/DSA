public class Strings 
{
    //assign a char and print Ascii value of it 
    public static void demo1(char ch)
    {
        System.out.println(ch);
        System.out.println((int)(ch));
    }

    //Assign a Ascii value to a character
    public static void demo2(char ch)
    {
        System.out.println();
        System.out.println(ch);
    }

    //print current character and next
    public static void demo3(char ch)
    {
        System.out.println();
        System.out.println(ch);
        System.out.println((char)(ch+1));
    }

    //print current character and befor character
    public static void demo4(char ch)
    {
        System.out.println();
        System.out.println(ch);
        System.out.println((char)(ch-1));

    }

    // convert from upper case to Lower case
    public static void demo5(char ch)
    {
        System.out.println();
        System.out.println(ch);
        System.out.println((char)(ch+32));

    }
    // convert from lower case to Upper case
    public static void demo6()
    {
        char ch = 'a';
        System.out.println();
        System.out.println(ch);
        System.out.println((char)(ch-32));

    }

    //create char array and dont intialize and print default
    public static void demo7()
    {
        // without loop aslo we can print char Array 
        char temp[] = new char[5];
        for(int i=0; i<temp.length; i++)
        {
            System.out.println(temp[i]+" ");
        }
        
    }
    
    //intialize and print those using loop
    public static void demo8()
    {
        
        char temp[] = {'A','B','c','D','E'};
        for(int i=0; i<temp.length; i++)
        {
            System.out.print(temp[i]+" ");
        }
        
    }

    //print length
    public static void demo9()
    {
        
        char temp[] = new char[2];

        System.out.println();
        System.out.println(temp.length);
        
        
    }

    //print Asscii stored as character
    public static void demo10()
    {
        
        char temp[] = {65,66,67,68,69};
        for(int i=0; i<temp.length; i++)
        {
            System.out.print(temp[i]+" ");
        }
        
    }

    //partial intialization
    public static void demo11()
    {
        System.out.println();
        char temp[] = new char[5];
        temp[0] = 'A';
        temp[1] = 'B';

        for(int i=0; i<temp.length; i++)
        {
            System.out.print(temp[i]+" ");
        }
        
    }

    //create string and print and find a length
    public static void demo12()
    {
        System.out.println();
        String name = "Bharath";
        System.out.println(name);
        System.out.println(name.length());
    }

    //print char at Even index
    public static void demo13()
    {
        System.out.println();
        char temp[] = {'a','b','c','d','e','f'};
        for(int i=0; i<temp.length; i++)
        {
            if(i%2 ==0)
            {
                System.out.print(temp[i]+" ");
            }
        }
    }

    //print all ascii value present in your name
    public static void demo14()
    {
        System.out.println();
        String name = "Bharath";
        for(int i=0;i<name.length();i++)
        {
        System.out.print((int)(name.charAt(i))+" ");
        }
    }

     //middele char of string
    public static void demo17()
    {
        System.out.println();
        String name = "Bharath";
       
        System.out.print(name.charAt(name.length()/2));
        
    }

     //find first char of string
    public static void demo16()
    {
        System.out.println();
        String name = "Bharath";
       
        System.out.print(name.charAt(0));
        
    }


    //print ascii value of 0---9
    public static void demo15()
    {
        System.out.println();
        // char temp[] = {'0','1','2','3','4','5','6','7','8','9'};
        // for(int i=0; i<temp.length; i++)
        // {
        //     System.out.print((int)temp[i]+" ");
        // }

        char temp = '0';
        while (temp<='9') 
        {
            System.out.print((int)(temp)+" ");
            temp++;
        }


    }



    public static void main(String[] args) 
    {
        //char ch = 'A';
        //char ch = 65;
        char ch = 'B';
        //char ch = 'a';

        demo1(ch);
        demo2(ch);
        demo3(ch);
        demo4(ch);
        demo5(ch);
        demo6();
        demo7();
        demo8();
        demo9();
        demo10();
        demo11();
        demo12();
        demo13();
        demo14();
        demo15();
        demo16();
        demo17();
        
    }

    
}