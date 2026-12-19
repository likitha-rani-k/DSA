/**
 * LeetCode #1572: Matrix Diagonal Sum
 * Difficulty: Easy
 * Language: Java
 * Date: 2026-12-19T11:19:52.913Z
 */

class Solution {
    public int diagonalSum(int[][] mat) {
        int rows = mat.length;
        int sum = 0;
        for(int i=0; i<mat.length; i++){
            sum += mat[i][i]; //all principal diagonal elements
            sum += mat[i][rows-1-i]; //secondary diagonal elements
        }
        if(rows%2 != 0){
            sum -= mat[rows/2][rows/2]; //center element for odd no.of rows
        }
    return sum;
    }
}