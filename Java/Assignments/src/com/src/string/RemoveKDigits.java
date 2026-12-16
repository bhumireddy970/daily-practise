package com.src.string;

import java.util.Stack;

public class RemoveKDigits {
    public static String removeKdigits(String num, int k) {
        Stack<Character> st = new Stack<>();

        for (char n : num.toCharArray()) {
            while (!st.empty() && st.peek() > n && k > 0) {
                st.pop();
                k--;
            }
            st.push(n);
        }

        while (!st.empty() && k > 0) {
            st.pop();
            k--;
        }

        StringBuilder sb = new StringBuilder();

        while (!st.empty())
            sb.append(st.pop());

        sb.reverse();

        while (sb.length() > 0 && sb.charAt(0) == '0')
            sb.deleteCharAt(0);

        return sb.length() > 0 ? sb.toString() : "0";
    }

    public static void main(String[] args) {
        String num = "1432219";
        int k = 3;
        System.out.println(removeKdigits(num, k));
    }
}
