public class MainQueueLL 
{
    public static void main(String[] args) 
    {
        QueueLL queue = new QueueLL();

        System.out.println(".............");
        System.out.println("Initially");
        System.out.println(".............");

        queue.display();

        System.out.println();

        System.out.println("is empty : "+ queue.isEmpty());//true

        System.out.println(".............");
        System.out.println("enqueue");
        System.out.println(".............");

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("Front Element : "+ queue.peek());//10

        System.out.println();

        System.out.println(".............");
        System.out.println("dequeue");
        System.out.println(".............");

        System.out.println();

        System.out.println(queue.dequeue());

        System.out.println();
    
        queue.display();

        System.out.println();

        System.out.println("......................");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        //After these queue becomes empty
        
        System.out.println();

        queue.display();

        System.out.println();

        System.out.println("is empty : "+ queue.isEmpty());//true

        System.out.println("try one more dequeue");

        System.out.println(queue.dequeue());//-1

        System.out.println();

        System.out.println("try peek" + queue.peek());//-1

    }
    
}
