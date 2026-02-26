package stack;
import java.util.ArrayList;
public class StackAl 
{
	 ArrayList<Integer> list = new ArrayList<>();

	   
	    public void push(int data) 
	    {
	        list.add(data);
	        System.out.print(data+" ");
	    }
	    

	   
	    public boolean isEmpty() 
	    {
	        return list.size() == 0;
	    }

	    public void pop() 
	    {
	        if (isEmpty()) 
	        {
	            return ;  
	        }
	        int top = list.remove(list.size() - 1);  
	        System.out.println("pop element " +top);
	    }

	   
	    public int peek() 
	   {
	        if (isEmpty()) 
	        {
	            return -1;  
	        }
	        return list.get(list.size() - 1);  
	    }

	public static void main(String[] args) 
	{
      StackAl stack = new StackAl();  
        
        
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println();
        stack.pop();
        System.out.println();
        System.out.println("empty element: " + stack.isEmpty());
	    System.out.println("peek element: " + stack.peek());
	   

       
        while (!stack.isEmpty()) 
        {
            System.out.println(stack.peek());  
            stack.pop(); 
        }

	}

}
