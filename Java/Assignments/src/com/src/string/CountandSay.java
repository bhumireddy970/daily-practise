package com.src.string;

public class CountandSay {
    public static String countAndSay(int n){
        String curr="1";
        for(int i=2;i<=n;i++)
        {
            StringBuilder next=new StringBuilder();
            int count=1;
            for(int j=1;j<curr.length();j++)
            {
                if(curr.charAt(j)==curr.charAt(j-1)) count++;
                else {
                    next.append(count).append(curr.charAt(j-1));
                    count=1;
                }
            }
            next.append(count).append(curr.charAt(curr.length()-1));
            curr=next.toString();
        }
        return curr;
    }

    public static void main(String[] args) {
        System.out.println(countAndSay(5));
        System.out.println(countAndSay(6));
    }
}
