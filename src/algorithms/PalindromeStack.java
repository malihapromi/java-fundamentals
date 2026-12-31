package algorithms;

import java.util.Stack;

public class PalindromeStack {

    public static boolean isPalindrome (String str) {
        str=str.replaceAll("[^A-Za-z]+", "").toUpperCase();
        Stack<Character> stack=new Stack<>();
        String str_rev="";

        for(int i=0;i<str.length();i++)
            stack.push(str.charAt(i));
        while(!stack.isEmpty())
            str_rev=str_rev+stack.pop();
        if(str.equals(str_rev))
            return true;
        else
            return false;
    }

    public static void main(String[] args) {
        System.out.println("Is \"Hannah\" a palindrome:"+isPalindrome("Hannah"));
        System.out.println("Is \"Madam, I’m Adam\" a palindrome:" + isPalindrome("Madam, I’m Adam"));
        System.out.println("Is \"Rotator\" a palindrome:"+isPalindrome("Rotator"));
        System.out.println("Is \"Elevator\" a palindrome:" + isPalindrome("Elevator"));
        System.out.println("Is \"ICSE\" a palindrome:"+isPalindrome("ICSE"));
        System.out.println("Is \"Learning Stacks\" a palindrome:"+ isPalindrome("Learning Stacks"));
    }
}
