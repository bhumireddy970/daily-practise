package com.src.Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class NQueen {
    public static List<List<String>> solveNQueens(int n){
        List<List<String>> result=new ArrayList<>();
        char[][] board=new char[n][n];
        for(char[] row:board)
            Arrays.fill(row,'.');
        int[] leftRow=new int[n];
        int[] lowerDiagonal=new int[2*n-1];
        int[] upperDiagonal=new int[2*n-1];

        sol(0,board,leftRow,upperDiagonal,lowerDiagonal,result,n);
        return result;
    }

    private static void sol(int col, char[][] board, int[] leftRow, int[] upperDiagonal, int[] lowerDiagonal, List<List<String>> result, int n) {
        if(col==n)
        {
            List<String> curr=new ArrayList<>();
            for(int i=0;i<n;i++)
                curr.add(new String(board[i]));
            result.add(curr);
            return;
        }
        for(int row=0;row<n;row++){
            if(leftRow[row]==0 && upperDiagonal[n-1+col-row]==0 && lowerDiagonal[col+row]==0){
                board[row][col]='Q';
                leftRow[row]=1;
                upperDiagonal[n-1+col-row]=1;
                lowerDiagonal[col+row]=1;
                sol(col+1,board,leftRow,upperDiagonal,lowerDiagonal,result,n);
                board[row][col]='.';
                leftRow[row]=0;
                upperDiagonal[n-1+col-row]=0;
                lowerDiagonal[col+row]=0;
            }
        }
    }


    public static void main(String[] args) {
        System.out.println(solveNQueens(4));
    }
}
