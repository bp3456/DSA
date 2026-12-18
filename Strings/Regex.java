public class Regex 
{
    public static void main(String[] args) 
    {
        String str = "a";

        System.out.println(str.matches(".")); //true

        System.out.println(str.matches("[abc]"));

        System.out.println(str.matches("[abc][vz]"));
        
        System.out.println(str.matches("[^abc]"));

        System.out.println(str.matches("[a-z1-7]"));

        System.out.println(str.matches("A|B"));

        System.out.println(str.matches("[xz]"));
        
    }
    
}
