package stack;
import java.util.*;

public class Stack_Using_queue 
{
	Queue<Integer> q = new LinkedList<> ();
	
	
	public void printStack()
	{
	    for(int x : q)
	    {
	        System.out.println(x);
	    }
	}

	public boolean isEmpty()
	{
		if(q.isEmpty()){
			return true;
		}
		return false;
	}
	
	public int top()
	{
		return q.peek();
	}
	
	public int size()
    {
        return q.size();
    }
	
	public void push (int val)
	{
		int size = q.size();
		q.add(val);
		
		for(int i =0;i<size;i++)
		{
			int x = q.remove();
			q.add(x);
		}
	}
	
	public int pop ()
	{
		if(isEmpty())
		{
			System.out.println(" queue is empty ");
			return-1;
		}
		int x = q.remove();
		return x;
	
	}

	public static void main(String[] args) 
	{
		Stack_Using_queue s = new Stack_Using_queue();

        System.out.println("Is Empty: " + s.isEmpty());

        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Top element: " + s.top());
        System.out.println();
        System.out.println("Stack size: " + s.size());
        System.out.println();
        s.printStack();

        System.out.println();
        System.out.println("Pop: " + s.pop());
        System.out.println("Pop: " + s.pop());
        System.out.println();
        
        s.printStack();
        System.out.println();
        System.out.println("Top after pop: " + s.top());
        System.out.println("Is Empty: " + s.isEmpty());

	}

}
