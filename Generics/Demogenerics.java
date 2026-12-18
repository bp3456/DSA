
public class Demogenerics 
{
    public static void main(String[] args) 
    {
        Box<Integer> box = new Box<Integer>(10);
        int value = box.get();
        System.out.println(value);

        System.out.println(box.isEmpty());

        Box<String> newbox = new Box<String>("Bharath");

        System.out.println(newbox.get());

        Pair<String,Integer> newpair = new Pair<String,Integer>("Bharath", 10);

        System.out.println(newpair.getKey());
        
    }
    
}
