public class MainQueue 
{
    public static void main(String[] args) 
    {
        MyQueue queue = new MyQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60);

        queue.display();

        System.out.println();

        System.out.println(queue.peek());

        System.out.println();

        queue.dequeue();
        queue.dequeue();
        queue.display();

    }
    
}
