package stack;
import java.util.*;

public class Stack_again1 
{
	
		private int arr[];
		private int size;
		int top ;
		
		public Stack_again1 (int size)
		{
			this.size =size;
			arr = new int [size];
		    top =-1;
			
		}
	
	
	
	
	public boolean isEmpty()
	{
		return top==-1;
	}
	
	public boolean isFull()
	{
		return top==size-1;
	}
	
	public int top()
	{
		return arr[0];
	}
	
	public int peek()
	{
		if(isEmpty()) return -1;
		
		return(arr[top]);
	}
	
	public void push(int data)
	{
		if(isFull()) 
		{
			System.out.println("overflow");
			return;
		}
		
		arr[++top] = data;
		System.out.println("pushed " + data);
	}
	
	public int pop ()
	{
		if(isEmpty())
		{
			return -1;
		}
		
		int x = arr[top];
		top--;
		return x;
	}
	
	public int size ()
	{
		return top+1;
	}
	
	static class Linkedlist
	{
		static class Node 
		{
			int data;
			Node next=null;
			
			public Node(int data)
			{
				this.data=data;
			}
		}
		
		Node head =null;
		Node tail = null;
		
		public boolean isEmpty()
		{
			return head==null;
		}
		
//		public boolean isFull()
//		{
//			return head==tail;
//		}
		
		public int top()
		{
			return head.data;
		}
		
		public void push(int data)
		{
			Node newNode = new Node(data);
			if(head==null || head.next==null)
				{
				   head=tail=newNode;
				  return ;
				}
			
			newNode.next = head;
			head=newNode;
		}
		
		public int pop()
		{
			if(isEmpty()) return -1;
			
			Node top = head;
			head = head.next;
			return top.data;
			
		}
		
		public int peek ()
		{
			if(isEmpty() )return-1;
			return top();
		}
	
	}
	
	
	static class Arraylist
	{
		ArrayList<Integer> a = new ArrayList<>();
		
		
		public boolean isEmpty()
		{
			return a.isEmpty();		
			
		}
		
		public int push(int data)
		{
			 a.add (data);
			 return data;
		}
		
		public int pop ()
		{
			if(a.isEmpty()) return -1;
			return a.remove(0);
		}
		
		public int peek()
		{
			if(a.isEmpty()) return -1;
			 return a.get(a.size() - 1);  
		}
	}
	
	static class queue
	{
		Queue<Integer> q = new LinkedList<>();
		
		public boolean empty()
		{
			return q.isEmpty();
		}
		
		public void printStack()
		{
			for(int i : q)
			{
				System.out.println(i);
			}
				
		}
		
		public int top()
		{
			return q.peek();
		}
		
		public int size()
		{
			return q.size();
		}
		
		public void push(int data)
		{
			int size = q.size();
			q.add(data);
			
			for(int i =0;i<size;i++)
			{
				int x = q.remove();
				q.add(x);
			}
		}
		
		public int pop()
		{
			if(q.isEmpty()) return-1;
			
			int x = q.remove();
			
			return x;
		}
		
		
	}
	

	public static void main(String[] args) 
	{
		

		    System.out.println("===== ARRAY STACK =====");
		    Stack_again1 s = new Stack_again1(3);

		    System.out.println("Empty: " + s.isEmpty());
		    s.push(10);
		    s.push(20);
		    s.push(30);
		    s.push(40); // overflow check

		    System.out.println("Peek: " + s.peek());
		    System.out.println("Size: " + s.size());

		    System.out.println("Pop: " + s.pop());
		    System.out.println("Pop: " + s.pop());
		    System.out.println("Pop: " + s.pop());
		    System.out.println("Pop: " + s.pop()); // underflow

		    System.out.println("\n===== LINKED LIST STACK =====");
		    Linkedlist ls = new Linkedlist();

		    System.out.println("Empty: " + ls.isEmpty());
		    ls.push(5);
		    ls.push(15);
		    ls.push(25);

		    System.out.println("Peek: " + ls.peek());
		    System.out.println("Pop: " + ls.pop());
		    System.out.println("Pop: " + ls.pop());
		    System.out.println("Pop: " + ls.pop());
		    System.out.println("Pop: " + ls.pop()); // underflow


		    System.out.println("\n===== ARRAYLIST STACK =====");
		    Arraylist al = new Arraylist();

		    System.out.println("Empty: " + al.isEmpty());
		    al.push(100);
		    al.push(200);
		    al.push(300);

		    System.out.println("Peek: " + al.peek());
		    System.out.println("Pop: " + al.pop());
		    System.out.println("Pop: " + al.pop());
		    System.out.println("Pop: " + al.pop());
		    System.out.println("Pop: " + al.pop()); // underflow


		    System.out.println("\n===== QUEUE STACK =====");
		    queue qs = new queue();

		    System.out.println("Empty: " + qs.empty());
		    qs.push(7);
		    qs.push(14);
		    qs.push(21);

		    qs.printStack();

		    System.out.println("Top: " + qs.top());
		    System.out.println("Pop: " + qs.pop());
		    System.out.println("Pop: " + qs.pop());
		    System.out.println("Pop: " + qs.pop());
		    System.out.println("Pop: " + qs.pop()); // underflow
		}


	}


