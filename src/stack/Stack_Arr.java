package stack;

class Stack 
{
                                    // hume 3 chz chy , aaray uska size and top 
	private int arr[];
	private int size;
	private int top; 
	
	public Stack(int size)
	{
		this.size=size;
		arr = new int[size];
		top =-1;
	}
	
	public boolean isFull()
	{
		if(top == size-1)
		{
		return true;
		}
		else 
		{
			return false;
		}
	}
	
	public boolean isEmpty()
	{
		if(top==-1)
		{
			return true;
		}
		else
		{
		return false;
		}
	}
	
	public int top()
	{
		if(isEmpty())
		{
			System.out.println(" stack is empty ");
		}
		
		return arr[top];
		
	}
	
	public int size() 
	{
        return top + 1;
	}
	public void push(int data)
	{
		if(isFull())   
			//if(top == size-1)  // top phle 0 , 1,,2,3,4 hua to overflow ho jayega n 
		{
			System.out.println(" stack overflow ");
			return;
		}
		arr[++top] =data;    // arr[0] = data rkh do 
		System.out.println(" stack push at index " + top + " : " + data );
	}
	
	
	
	public void pop()
	{
		if(isEmpty())
		{
			System.out.println(" stack is empty ");
			return ;
		}
		
		int x = arr[top];
		top--;
		System.out.println(" popped elemet : " + x);
		
		
	}
}
	public class Stack_Arr
	{
	
	public static void main(String[] args)
	{
		Stack stack = new Stack(5);
		// Push elements into the stack
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        
        // Attempt to push an element into a full stack
        stack.push(60);  // This should cause an overflow
//
        // Check the top element
        System.out.println("Top element: " + stack.top());
        stack.pop();
        stack.pop();

    
//
        // Check the size of the stack
        System.out.println("Stack size: " + stack.size());

        // Check if the stack is empty
        System.out.println("Is stack empty? " + stack.isEmpty());

        // Check if the stack is full
        System.out.println("Is stack full? " + stack.isFull());

	}

}
