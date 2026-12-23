package com.src.string;

public class ThousandSeparator {
    public static String thousandSeparator(int n) {
        int count=0;
        String str=Integer.toString(n);
        StringBuilder sb=new StringBuilder();
        for(int i=str.length()-1;i>=0;i--)
        {
            if(count==3)
            {
                sb.append('.');
                count=0;
            }
            sb.append(str.charAt(i));
            count++;


        }
        return sb.reverse().toString();
    }

    public static void main(String[] args) {
        System.out.println(thousandSeparator(12345678));
    }
}
