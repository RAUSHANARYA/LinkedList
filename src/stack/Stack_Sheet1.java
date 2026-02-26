package stack;

import java.util.*;

public class Stack_Sheet1 {

    
    // Q1, Q2, Q3, Q4 → Stack using LinkedList
 
    static class StackLinkedList
    {

        static class Node
        {
            int data;
            Node next;
            Node(int d)
            {
            	data=d; 
            }
        }

        Node top=null;

        void push(int x)
        {
            Node n=new Node(x);
            n.next=top;
            top=n;
            System.out.println(x+" pushed");
        }

        int pop()
        {
            if(top==null)
            {
                System.out.println("Stack Empty");
                return -1;
            }
            int x=top.data;
            top=top.next;
            System.out.println(x+" popped");
            return x;
        }

        int peek()
        {
            if(top==null)
            {
                System.out.println("Stack Empty");
                return -1;
            }
            System.out.println("Top = "+top.data);
            return top.data;
        }
    }


  
    // Q5, Q6, Q7, Q8 → Stack using ArrayList

    static class StackArrayList 
    {

        ArrayList<Integer> list=new ArrayList<>();

        void push(int x)
        {
            list.add(x);
            System.out.println(x+" pushed");
        }

        int pop()
        {
            if(list.isEmpty())
            {
                System.out.println("Stack Empty");
                return -1;
            }
            int x=list.remove(list.size()-1);
            System.out.println(x+" popped");
            return x;
        }

        int peek()
        {
            if(list.isEmpty())
            {
                System.out.println("Stack Empty");
                return -1;
            }
            System.out.println("Top = "+list.get(list.size()-1));
            return list.get(list.size()-1);
        }
    }


    
    // Q9, Q10, Q11, Q12 → Stack using Array
   
    static class StackArray 
    {

        int arr[]=new int[5];
        int top=-1;

        void push(int x)
        {
            if(top==arr.length-1)
            {
                System.out.println("Overflow");
                return;
            }
            arr[++top]=x;
            System.out.println(x+" pushed");
        }

        int pop()
        {
            if(top==-1)
            {
                System.out.println("Underflow");
                return -1;
            }
            int x=arr[top--];
            System.out.println(x+" popped");
            return x;
        }

        int peek()
        {
            if(top==-1)
            {
                System.out.println("Stack Empty");
                return -1;
            }
            System.out.println("Top = "+arr[top]);
            return arr[top];
        }
    }


   
    public static void main(String[] args) {

        System.out.println("=== Stack using LinkedList ===");
        StackLinkedList s1=new StackLinkedList();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.peek();
        s1.pop();
        s1.peek();


        System.out.println("\n=== Stack using ArrayList ===");
        StackArrayList s2=new StackArrayList();
        s2.push(1);
        s2.push(2);
        s2.push(3);
        s2.peek();
        s2.pop();
        s2.peek();


        System.out.println("\n=== Stack using Array ===");
        StackArray s3=new StackArray();
        s3.push(5);
        s3.push(6);
        s3.push(7);
        s3.peek();
        s3.pop();
        s3.peek();
    }
}

