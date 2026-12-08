package com.src.greedy;

import java.util.Stack;

public class RemoveDuplicateLetters {
    public static String removeDuplicateLetters(String s) {
        int[] lastIndex=new int[26];
        int n=s.length();
        for(int i=0;i<n;i++)
            lastIndex[s.charAt(i)-'a']=i;

        boolean[] visited=new boolean[26];
        Stack<Integer> st=new Stack<>();

        for(int i=0;i<n;i++)
        {
            int curr=s.charAt(i)-'a';
            if(visited[curr]) continue;
            while(!st.empty() && st.peek()>curr && i<lastIndex[st.peek()])
                visited[st.pop()]=false;
            st.push(curr);
            visited[curr]=true;
        }

        StringBuilder sb=new StringBuilder();
        while(!st.empty())
            sb.append((char)(st.pop()+'a'));
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicateLetters("cbacdcbc"));
    }
}
