package com.src.string;

public class StudentAttendanceRecordI {
    public static boolean checkRecord(String s) {
        int abs=0,late=0;

        for(char c : s.toCharArray())
        {
            if(c=='A')
            {
                abs++;
                if(abs>=2) return false;
            }
            if(c=='L')
            {
                late++;
                if(late>=3) return false;
            }
            else late=0;


        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(checkRecord("PPALLAP"));
    }
}
