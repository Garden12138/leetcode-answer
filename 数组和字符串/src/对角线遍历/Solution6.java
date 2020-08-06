package 对角线遍历;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个含有 M x N 个元素的矩阵（M 行，N 列），请以对角线遍历的顺序返回这个矩阵中的所有元素
 *
 输入:
 [
 [ 1, 2, 3, 9 ],
 [ 4, 5, 6, 9 ],
 [ 7, 8, 9, 9 ]
 ]
 输出:  [1,2,4,7,5,3,6,8,9]
 */
class Solution6 {
    public int[] findDiagonalOrder(int[][] matrix) {
        //声明遍历存储的数组
        int[] arr = new int[matrix.length * matrix[0].length];
        //初始化
        int i = 0,j = 0;
        boolean isDiagonalRight = true;
        return arr;
    }

    public static void main(String[] args) {
        Solution6 solution6 = new Solution6();
        solution6.findDiagonalOrder(new int[][]{{1,2,3,},{4,5,6},{7,8,9}});
    }
}