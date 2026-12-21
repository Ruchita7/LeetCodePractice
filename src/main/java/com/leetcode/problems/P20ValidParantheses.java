package com.leetcode.problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/*
Given a string s containing just the characters '(', ')', '{', '}', '[' and ']', determine if the input string is valid.

An input string is valid if:

Open brackets must be closed by the same type of brackets.
Open brackets must be closed in the correct order.
Every close bracket has a corresponding open bracket of the same type.


Example 1:

Input: s = "()"

Output: true

Example 2:

Input: s = "()[]{}"

Output: true

Example 3:

Input: s = "(]"

Output: false

Example 4:

Input: s = "([])"

Output: true

Example 5:

Input: s = "([)]"

Output: false



Constraints:

1 <= s.length <= 104
s consists of parentheses only '()[]{}'.
 */
public class P20ValidParantheses {

    //use stack for matfching
    public boolean isValid(String s) {
        Stack<Character> brStack = new Stack<>();

        if (s.length() % 2 == 1) return false;

        Map<Character, Character> braceMap = new HashMap<>();
        braceMap.put(']', '[');
        braceMap.put(')', '(');
        braceMap.put('}', '{');


        for (char c : s.toCharArray()) {
            if (braceMap.containsKey(c)) {
                if (!brStack.isEmpty() && brStack.peek() == braceMap.get(c)) {
                    brStack.pop();

                } else {
                    return false;
                }
            } else {
                brStack.push(c);
            }
        }
        return brStack.isEmpty();

    }
}
