package com.src.string;

public class MaximumNestingDepthParentheses {
    public static int maxDepth(String s) {
        int curr=0,max=0;
        for(char c : s.toCharArray())
        {
            if(c=='(')
            {
                curr++;
                max=Math.max(curr,max);
            }
            else if(c==')')
                curr--;
        }
        return max;
    }

    public static void main(String[] args) {
        System.out.println(maxDepth("(1)+((2))+(((3)))"));
    }
}
