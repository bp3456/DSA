public class MainCircularQueue 
{
    public static void main(String[] args) 
    {
        Circular queue = new Circular(7);

        System.out.println("initialy");

        queue.display();

        System.out.println();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);
        
        System.out.println("\n Current queue elements");
        queue.display();

        System.out.println("\n Front Element : "+ queue.front);

        IO.println("trying to insert 70");
        queue.enqueue(70);

        System.out.println("delete : "+ queue.dequeue());
        System.out.println("delete : "+ queue.dequeue());

        //current queue - 30,40,50

        System.out.println("\nQueue Element Afetr Deletion of 10 and 20");
        queue.display();

        System.out.println("front Element now : "+queue.front()); // 30

        System.out.println("\n trying to insert 70 and 80");

        queue.enqueue(70);
        queue.enqueue(80);

        System.out.println("Now the queue elements are : ");
        queue.display();

        System.out.println("Front element : "+queue.front());//30 


        
    }
    
}
