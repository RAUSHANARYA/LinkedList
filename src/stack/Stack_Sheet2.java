package stack;

import java.util.*;

public class Stack_Sheet2 {

    // Q1. Stack using single queue
    static class StackUsingQueue {
        Queue<Integer> q = new LinkedList<>();

        void push(int x) {
            q.add(x);

            for (int i = 0; i < q.size() - 1; i++) {
                q.add(q.remove());
            }
        }

        int pop() {
            return q.remove();
        }

        int peek() {
            return q.peek();
        }
    }

    // Q2. Balanced brackets
    static boolean isBalanced(String s) {
        java.util.Stack<Character> st = new java.util.Stack<>();

        for (char c : s.toCharArray()) {

            if (c == '(' || c == '{' || c == '[')
                st.push(c);

            else {
                if (st.isEmpty()) return false;

                char top = st.pop();

                if ((c == ')' && top != '(') ||
                    (c == '}' && top != '{') ||
                    (c == ']' && top != '['))
                    return false;
            }
        }

        return st.isEmpty();
    }

    // Q3. Reverse string using stack
    static String reverseString(String str) {
        java.util.Stack<Character> st = new java.util.Stack<>();

        for (char c : str.toCharArray())
            st.push(c);

        String rev = "";
        while (!st.isEmpty())
            rev += st.pop();

        return rev;
    }

    // Q4. Reverse array using stack
    static void reverseArray(int arr[]) {
        java.util.Stack<Integer> st = new java.util.Stack<>();

        for (int x : arr)
            st.push(x);

        for (int i = 0; i < arr.length; i++)
            arr[i] = st.pop();
    }

    // Q5. Palindrome using stack
    static boolean isPalindrome(String str) {
        java.util.Stack<Character> st = new java.util.Stack<>();

        for (char c : str.toCharArray())
            st.push(c);

        for (char c : str.toCharArray()) {
            if (c != st.pop())
                return false;
        }

        return true;
    }

    public static void main(String[] args) {

        // Q1 Demo
        StackUsingQueue s = new StackUsingQueue();
        s.push(10);
        s.push(20);
        s.push(30);
        System.out.println("Pop = " + s.pop());

        // Q2 Demo
        System.out.println(isBalanced("{[()]}"));

        // Q3 Demo
        System.out.println(reverseString("HelloWorld"));

        // Q4 Demo
        int arr[] = {10,20,30,40,50};
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));

        // Q5 Demo
        System.out.println(isPalindrome("madam"));
    }
}

