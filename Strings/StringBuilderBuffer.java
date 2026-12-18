public class StringBuilderBuffer 
{
    public static void main(String[] args) 
    {
        demoappend();
        demoinsert();
        demoDelete();
        demoReplace();
        demoreverse();
        democapacity();
        demoSetCharAt();
        demoSEtLength();
        demoStringBufferMethod();
        demoensurecapacity();
        demosubString();
        demotoString();
    }
    
    //append() -- add text to the end
    public static void demoappend()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.append("programming");

        System.out.println(sb);
    
    }

    // insert()
    public static void demoinsert()
    {
        StringBuilder sb = new StringBuilder("Jva");

        sb.insert(1,"a");

        System.out.println(sb);

    }

    // delete()
    public static void demoDelete()
    {
        StringBuilder sb = new StringBuilder("Java Programming");

        sb.delete(4, 16);

        System.out.println(sb);
    }

    //replace()
    public static void demoReplace()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.replace(0, 4, "Python");

        System.out.println(sb);

    }

    //reverse()
    public static void demoreverse()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.reverse();

        System.out.println(sb);

    }

    // capacity()
    public static void democapacity()
    {
        StringBuilder sb = new StringBuilder("java");

        System.out.println(sb.capacity());
    }

    //ensureCapacity()-- tells Java to ensure that the StringBuilder can store at least given amount of  characters. eg--50
    public static void demoensurecapacity()
    {
        StringBuilder sb = new StringBuilder();

        System.out.println(sb.length());
        System.out.println(sb.capacity());

        sb.ensureCapacity(50);

        System.out.println(sb.length());
        System.out.println(sb.capacity());
    }
    

    //setCharAt()
    public static void demoSetCharAt()
    {
        StringBuilder sb = new StringBuilder("Java");

        sb.setCharAt(0, 'k');

        System.out.println(sb);
    }

    //setLength
    public static void demoSEtLength()
    {
        StringBuilder sb = new StringBuilder("Programming");

        sb.setLength(7);

        System.out.println(sb);//Program


    }

    //substring()
    public static void demosubString()
    {
        String str = "Programming";

        System.out.println(str.substring(3));

        System.out.println(str.substring(3, 7));
    }

    //toString() -- it used to convert from String builder to normal string
    public static void demotoString()
    {
        StringBuffer sb  = new StringBuffer("Java");//mutable

        String str = sb.toString();//immutable

        System.out.println(str);

    }
    


    //String Buffer -- same methods are availablemin String buffer too

    // Difference : Thread safe(synchronized)
    public static void demoStringBufferMethod()
    {
        StringBuffer sb = new StringBuffer("Java");

        sb.append("programming");
        sb.reverse(); //reversed after appending

        //implement other methods here
        System.out.println(sb);

    }


}
