package stack;

public class Stack_LinkedList 
{
 private static class Node 
  {
	  int data;
	  Node next ;
	  
	  Node (int data)
	  {
		  this.data = data;
		  next = null;
	  }
  }
 private static Node head = null;
 public boolean isEmpty()
 {
	 if(head==null) 
		 {
		 return true;
		 }
	 return false;
 }
 
 public void push(int data)
 {
	 Node newNode  = new Node ( data);
	 if (head == null) {
         head = newNode;
         return;
     }
	
	 
	 newNode.next = head;
	 head = newNode;
	
 }
 
 public void pop ()
 {
	 if(isEmpty())
	 {
		 return;
	 }
	 Node top =head;
	 head = head.next;
	 System.out.println("pop :"+ top.data);
 }
 
 public int peek()
 {
	 if(isEmpty())
	 {
		 return-1;
	 }
	 
	 return head.data;  
	 
 }
  




	public static void main(String[] args) 
	{
		Stack_LinkedList stack = new Stack_LinkedList();
		
		stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
		
		
		
        while (!stack.isEmpty()) {
            System.out.println("push :" + stack.peek());  // Print the top element
           stack.pop();  // Pop the top element

	}

}
}
