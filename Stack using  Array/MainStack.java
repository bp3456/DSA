public class MainStack 
{
    public static void main(String[] args) 
    {
        Stack  stack = new Stack(5);
        
        System.out.println("is Empty : "+stack.isEmpty());

        System.out.println();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("Top Element : "+stack.stacktop());

        System.out.println();

        System.out.println("Element at postion 1 "+ stack.peek(1));
        System.out.println("Element at postion 2 "+ stack.peek(2));
        System.out.println("Element at postion 3 "+ stack.peek(3));
        System.out.println("Element at postion 4 "+ stack.peek(4));
        System.out.println("Element at postion 5 "+ stack.peek(5));

        System.out.println();

        System.out.println("Deleted : "+stack.pop());
        System.out.println("Deleted : "+stack.pop());

        System.out.println();

        stack.display();

        System.out.println();

        System.out.println("is Empty : "+stack.isEmpty());
        System.out.println("is Full : "+stack.isFull());

    }
    
}
