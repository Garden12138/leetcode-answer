package 零一矩阵;

import java.util.LinkedList;

/**
 * 给定一个由 0 和 1 组成的矩阵，找出每个元素到最近的 0 的距离。
 * 两个相邻元素间的距离为 1 。
 *
 * 示例1：
 * 输入：
 * 0 0 0
 * 0 1 0
 * 0 0 0
 * 输出：
 * 0 0 0
 * 0 1 0
 * 0 0 0
 * 示例2：
 * 输入：
 * 0 0 0
 * 0 1 0
 * 1 1 1
 * 输出：
 * 0 0 0
 * 0 1 0
 * 1 2 1
 * Created by Garden on 2020/9/17.
 */
public class Solution34 {

    public int[][] updateMatrix(int[][] matrix) {
        //使用广度优先搜索（BFS）
        //遍历二维数组，
        // 将所有0元素索引入队（每个0元素作为初始节点搜索），入队后记录已入队队列状态
        // 若队列不为空，则出队且出队索引的邻居（未越界，未进入队列）入队并且赋值邻居距离值（=出队元素值 + 1）

        //判空
        if (0 == matrix.length) {
            return matrix;
        }

        //辅助数组，存储索引偏移量，如↑，→，↓，←
        int[][] indexOffset = new int[][]{{1, 0}, {0, 1}, {-1, 0}, {0, -1}};
        //声明辅助队列
        LinkedList<Integer> queue = new LinkedList<>();

        //遍历二维数组，将所有0元素索引入队,非0元素设置为-1，代表需处理且未进入队列元素状态
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (0 == matrix[i][j]) {
                    queue.addLast(i * matrix[0].length + j);
                }else {
                    matrix[i][j] = -1;
                }
            }
        }

        //队列搜索
        while (!queue.isEmpty()) {
            //出队，获取出队索引
            int currIndex = queue.removeFirst();
            int currIndexI = currIndex / matrix[0].length;
            int currIndexJ = currIndex % matrix[0].length;
            //根据当前出队索引的邻居偏移量，获取邻居索引入队
            for (int k = 0; k < indexOffset.length; k++) {
                int nextIndexI = currIndexI + indexOffset[k][0];
                int nextIndexJ = currIndexJ + indexOffset[k][1];
                //未出界，未进入过队列，邻居入队并且赋值距离
                if (inArea(nextIndexI, nextIndexJ, matrix.length, matrix[0].length)
                        && -1 == matrix[nextIndexI][nextIndexJ]){
                    matrix[nextIndexI][nextIndexJ] = matrix[currIndexI][currIndexJ] + 1;
                    queue.addLast(nextIndexI * matrix[0].length + nextIndexJ);
                }
            }
        }
        return matrix;
    }

    public boolean inArea(int i, int j, int rows, int cols) {
        return (i >= 0 && i < rows) && (j >= 0 && j < cols);
    }

    public static void main(String[] args) {
        Solution34 solution34 = new Solution34();
        int[][] matrix = solution34.updateMatrix(new int[][]{{0,0,0},{0,1,0},{1,1,1}});
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                System.err.print(matrix[i][j] + " ");
            }
            System.err.println();
        }
    }

}
