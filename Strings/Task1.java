public class Task1
{
    public static void main(String[] args) 
    {
        String str = " Contact at bharath@gmail.com";
        String gmail = "gmail.com";
        System.out.println(str.indexOf("b"));
        System.out.println(str.substring(12));
        System.out.println(str.indexOf("@"));
        System.out.println(str.substring(20).equals(gmail));


        String str1 = "10100110";
        System.out.println(str1.matches("[0-1]+"));


        String str2 = "234ABF";
        System.out.println(str2.matches("[0-9A-F]+"));

        String str3 = "01|12|2000";
        System.out.println(str3.matches("[0-3][0-9]\\|[0-1][0-9]\\|[0-9]{4}"));

    }
    
}
