import java.util.ArrayList;

public class MyStack 
{
    ArrayList<Integer> values;
    int size = 0;

    MyStack(int size)
    {
        this.size = size;
        values = new ArrayList<Integer>();
    }
    public void push(Integer data)
    {
        if(this.values.size() == this.size)
        {
            System.out.println("Stack is full");
            return ;
        }
        this.values.addLast(data);

    }

    public Integer pop()
    {
        if(this.values.size() == 0)
        {
            System.out.println("stack is empty");
            return -1;
        }
        return this.values.removeLast();
    }

    public Integer peek()
    {
        return this.values.getLast();
    }

    public boolean isEmpty()
    {
        return (this.values.size()==0);
    }
    

}
