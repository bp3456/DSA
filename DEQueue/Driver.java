public class Driver 
{
    public static void main(String[] args) 
    {
        DEqueueArray dequeue = new DEqueueArray(5);

        System.out.println("insert Rear");

        dequeue.insertRear(10);
        dequeue.insertRear(20);
        dequeue.insertRear(30);

        dequeue.display();

        System.out.println();

        System.out.println("insert front");

        dequeue.insertFront(5);
        dequeue.insertFront(2);

        dequeue.display();

        System.out.println();

        System.out.println("delete Front :" + dequeue.deleteFront());
        dequeue.display();

        System.out.println();

        System.out.println("Delete rear : "+ dequeue.deleteRear());

        dequeue.display();

        System.out.println();

        System.out.println("Insert Rear");
        dequeue.insertRear(40);
        dequeue.display();

        System.out.println();

        System.out.println("insert front");
        dequeue.insertFront(1);

        dequeue.display();
        
    }
    
}
