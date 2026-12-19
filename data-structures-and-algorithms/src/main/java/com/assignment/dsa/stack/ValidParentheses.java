package com.assignment.dsa.stack;

import java.util.ArrayDeque;
import java.util.Deque;

/** Problem 1: Check whether brackets are balanced and correctly nested. */
public class ValidParentheses {
    public boolean isValid(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : s.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') stack.push(ch);
            else {
                if (stack.isEmpty()) return false;
                char open = stack.pop();
                if ((ch == ')' && open != '(') || (ch == ']' && open != '[')
                        || (ch == '}' && open != '{')) return false;
            }
        }
        return stack.isEmpty();
    }
}
