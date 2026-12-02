package com.src.Recursion;

import java.util.Arrays;

public class NQueenII {
    static int count=0;
    public static int totalNQueens(int n) {
        char[][] board=new char[n][n];
        for(char[] row:board)
            Arrays.fill(row,'.');
        int[] leftRow=new int[n];
        int[] lowerDiagonal=new int[2*n-1];
        int[] upperDiagonal=new int[2*n-1];
        sol(0,board,leftRow,upperDiagonal,lowerDiagonal,n);
        return count;
    }

    private static void sol(int col, char[][] board, int[] leftRow, int[] upperDiagonal, int[] lowerDiagonal, int n) {
        if(col==n)
        {
            count++;
            return;
        }
        for(int row=0;row<n;row++){
            if(leftRow[row]==0 && upperDiagonal[n-1+col-row]==0 && lowerDiagonal[col+row]==0){
                board[row][col]='Q';
                leftRow[row]=1;
                upperDiagonal[n-1+col-row]=1;
                lowerDiagonal[col+row]=1;
                sol(col+1,board,leftRow,upperDiagonal,lowerDiagonal,n);
                board[row][col]='.';
                leftRow[row]=0;
                upperDiagonal[n-1+col-row]=0;
                lowerDiagonal[col+row]=0;
            }
        }
    }

    public static void main(String[] args) {
        System.out.println(totalNQueens(4));
    }
}
