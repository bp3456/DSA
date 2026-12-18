import java.util.ArrayDeque;


public class ArrayDequeueDemo 
{

    void main() 
    {
        demoArrayDequeue();
        
    }

    public static void demoArrayDequeue()
    {
        ArrayDeque<Integer> mydata = new ArrayDeque<>();
        //Queue<Integer> myQueue = new ArrayDeque<>();
           
        //stack
        mydata.push(1);
        mydata.push(2);
        System.out.println(mydata);
        System.out.println(mydata.pop());
        System.out.println(mydata);
        
        //Queue
        mydata.offer(2);
        mydata.offer(5);
        System.out.println(mydata);
        System.out.println(mydata.poll());
        System.out.println(mydata);

        //Dequeue -- Doubly ENded Queue
        mydata.addFirst(1);
        mydata.addFirst(2);
        System.out.println(mydata);
        System.out.println(mydata.removeFirst());

        mydata.addLast(2);
        mydata.addLast(2);
        System.out.println(mydata); 
        System.out.println(mydata.removeLast());
    }
    
}
