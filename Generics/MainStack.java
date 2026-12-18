public class MainStack 
{
    public static void main(String[] args) 
    {
        MyStack newstack = new MyStack(4);

        newstack.push(10);
        newstack.push(20);
        newstack.push(30);
        newstack.push(40);
        newstack.push(50);

        System.out.println(newstack.peek());

        
    }
    
}
