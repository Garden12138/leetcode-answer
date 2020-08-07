package 对角线遍历;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个含有 M x N 个元素的矩阵（M 行，N 列），请以对角线遍历的顺序返回这个矩阵中的所有元素
 *
 输入:
 [
 [ 1, 2, 3],
 [ 4, 5, 6],
 [ 7, 8, 9]
 ]
 输出:  [1,2,4,7,5,3,6,8,9]
 */
class Solution6 {
    public int[] findDiagonalOrder(int[][] matrix) {
        //判空
        if (matrix.length == 0) {
            return new int[]{};
        }
        //声明遍历存储的数组
        int[] arr = new int[matrix.length * matrix[0].length];
        //确认循环趟数 => 最后一位元素坐标之和减1（i + j + 1）
        int numbers = (matrix.length - 1) + (matrix[0].length - 1) + 1;
        //对角线循环
        for(int currentlyNum = 1,k = 0; currentlyNum <= numbers; currentlyNum++){
            System.err.println("当前趟数：" + currentlyNum + " 被2整除：" + (currentlyNum % 2));
            if (currentlyNum % 2 == 0){
                //偶数趟 1. i + j = currentlyNum - 1 2. i递增，j递减 => i+1，j-1
                //确认初始值 j取最大值
                int beginj = (currentlyNum - 1) > (matrix[0].length - 1)
                        ? (matrix[0].length - 1) : (currentlyNum - 1);
                int begini = (currentlyNum - 1) - beginj;
                System.err.println("偶数趟 初始值：" + begini + "," + beginj);
                //确认结束值 i取最大值
                int endi = (currentlyNum - 1) > (matrix.length - 1)
                        ? (matrix.length - 1) : (currentlyNum - 1);
                int endj = (currentlyNum - 1) - endi;
                System.err.println("偶数趟 结束值：" + endi + "," + endj);
                //循环存储
                for (;;){
                    arr[k] = matrix[begini][beginj];
                    System.err.println("下标k：" + k + "存储：" + arr[k]);
                    begini += 1;
                    beginj -= 1;
                    k++;
                    if (begini > endi && beginj < endj){
                        break;
                    }
                }
            }else {
                //奇数趟 1. i + j = currentlyNum - 1 2. i递减，j递增 => i-1，j+1
                //确认初始值 i取最大值
                int begini = (currentlyNum - 1) > (matrix.length - 1)
                        ? (matrix.length - 1) : (currentlyNum - 1);
                int beginj = (currentlyNum - 1) - begini;
                System.err.println("奇数趟 初始值：" + begini + "," + beginj);
                //确认结束值 j取最大值
                int endj = (currentlyNum - 1) > (matrix[0].length - 1)
                        ? (matrix[0].length - 1) : (currentlyNum - 1);
                int endi = (currentlyNum - 1) - endj;
                System.err.println("奇数趟 结束值：" + endi + "," + endj);
                //循环存储
                for (;;){
                    arr[k] = matrix[begini][beginj];
                    System.err.println("下标k：" + k + "存储：" + arr[k]);
                    begini -= 1;
                    beginj += 1;
                    k++;
                    if (begini < endi && beginj > endj){
                        break;
                    }
                }
            }
        }

        //输出
        for (int i = 0; i < arr.length; i++){
            System.err.print(arr[i] + " ");
        }

        return arr;
    }

    public static void main(String[] args) {
        Solution6 solution6 = new Solution6();
        solution6.findDiagonalOrder(new int[][]{{1,2,3,},{4,5,6},{7,8,9}});
    }
}