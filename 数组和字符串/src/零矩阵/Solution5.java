package 零矩阵;

import java.util.HashSet;
import java.util.Set;

/**
 * 编写一种算法，若M × N矩阵中某个元素为0，则将其所在的行与列清零输入：
 [
 [0,1,2,0],
 [3,4,5,2],
 [1,3,1,5]
 ]
 输出：
 [
 [0,0,0,0],
 [0,4,5,0],
 [0,3,1,0]
 ]
 */
class Solution5 {
    public void setZeroes(int[][] matrix) {
        //循环遍历，分别记录元素为0的下标i,j
        Set<Integer> iset = new HashSet<>();
        Set<Integer> jset = new HashSet<>();
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0;j < matrix[i].length; j++) {
                if (0 == matrix[i][j]) {
                    iset.add(i);
                    jset.add(j);
                }
            }
        }
        //扫描行，对行清零
        for (int i = 0; i < matrix.length; i++){
            if (iset.contains(i)){
                for (int j = 0; j < matrix[i].length; j++) {
                    matrix[i][j] = 0;
                }
            }
        }
        //对列清零
        for (int j = 0; j < matrix[0].length; j++){
            if (jset.contains(j)){
                for (int i = 0; i < matrix.length; i++) {
                    matrix[i][j] = 0;
                }
            }
        }
        //输出
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0;j < matrix[i].length; j++) {
                System.err.print(matrix[i][j] + " ");
            }
            System.err.println();
        }
    }

    public static void main(String[] args) {
        Solution5 solution5 = new Solution5();
        solution5.setZeroes(new int[][]{{0,1,2,0},{3,4,5,2},{1,3,1,5}});
    }
}