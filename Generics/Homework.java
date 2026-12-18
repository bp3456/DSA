import java.util.ArrayList;

public class Homework  
{
    public static void main(String[] args) 
    {
        ArrayList<String> batch2 = new ArrayList<>();
        batch2.add("Sachin");
        batch2.add("harsha");
        batch2.add("shreyas");
         
        batch2.addFirst("Bharath");
        batch2.addLast("milan");
        for(int i=0; i<batch2.size(); i++)
        {
            String name = batch2.get(i);
            System.out.println(name + " " + name.length());
        }

        batch2.removeFirst();
        batch2.removeLast();

        System.out.println("after removing");

        for(int i=0; i<batch2.size(); i++)
        {
            String name = batch2.get(i);
            System.out.println(name + " " + name.length());
        }

        if(batch2.contains("Sachin"))
        {
            System.out.println("Sachin is in batch2");
        }
        

        // for (String name : batch2) 
        // {
                
        // }
    }
}
