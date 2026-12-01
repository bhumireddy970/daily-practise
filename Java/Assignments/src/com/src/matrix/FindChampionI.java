package com.src.matrix;

public class FindChampionI {
    public static int findChampion(int[][] grid) {
        int stronger=0;
        for(int i=0;i<grid.length;i++)
            if(grid[i][stronger] == 1) stronger=i;
        return stronger;
    }

    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 0, 0}, {1, 0, 1}, {0, 0, 0}};
        System.out.println(findChampion(grid));
    }
}
