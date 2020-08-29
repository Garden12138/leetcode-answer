package 岛屿数量;

import java.util.LinkedList;

/**
 * 给你一个由 '1'（陆地）和 '0'（水）组成的的二维网格，请你计算网格中岛屿的数量。
 * 岛屿总是被水包围，并且每座岛屿只能由水平方向或竖直方向上相邻的陆地连接形成。
 * 此外，你可以假设该网格的四条边均被水包围。
 *
 * 示例1：
 * 输入:
 * [
 * ['1','1','1','1','0'],
 * ['1','1','0','1','0'],
 * ['1','1','0','0','0'],
 * ['0','0','0','0','0']
 * ]
 * 输出: 1
 *
 * 示例2：
 * 输入:
 * [
 * ['1','1','0','0','0'],
 * ['1','1','0','0','0'],
 * ['0','0','1','0','0'],
 * ['0','0','0','1','1']
 * ]
 * 输出: 3
 * 解释: 每座岛屿只能由水平和/或竖直方向上相邻的陆地连接而成。
 *
 * Created by Garden on 2020-08-29 11:33
 */
public class Solution23 {

    public int numIslands(char[][] grid) {
        //使用广度优先搜索（BFS）
        //循环遍历二维数组，将未访问即未进入队列且元素值为1的索引（根结点）入队（入队后必须记录已入队列状态），若队列不为空，则出队且出队索引的邻居（未越界，未进入队列，元素值为1）入队

        //判空
        if (0 == grid.length) {
            return 0;
        }
        //辅助数组，存储索引邻居偏移量，如顺时针顺序，上，右，下，左
        int[][] indexOffset = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        //辅助数组，记录入队索引的状态为已进入队列
        boolean[][] isEnQueue = new boolean[grid.length][grid[0].length];
        //连续面积数量（岛屿数量）
        int count = 0;

        //循环遍历二维数组
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                //连续面积根节点
                if (!isEnQueue[i][j] && '1' == grid[i][j]) {
                    //递增连续面积数量
                    count++;
                    //声明该面积的辅助队列
                    LinkedList<Integer> queue = new LinkedList<>();
                    //根节点索引（使用 i * 列数 + j的数据格式存储，便于出队后可通过做除或取模获取索引i,j）入队
                    queue.addLast(i * grid[0].length + j);
                    //记录该节点已进入队列
                    isEnQueue[i][j] = true;
                    //开始使用辅助队列进行广度优先搜索
                    while (!queue.isEmpty()) {
                        //出队,获取出队索引
                        int currIndex = queue.removeFirst();
                        int currIndexI = currIndex / grid[0].length;
                        int currIndexJ = currIndex % grid[0].length;
                        //根据当前出队索引的邻居偏移量，获取邻居索引入队
                        for (int k = 0; k < indexOffset.length; k++) {
                            int nextIndexI = currIndexI + indexOffset[k][0];
                            int nextIndexJ = currIndexJ + indexOffset[k][1];
                            //未出界，未进入过队列，元素值为1的邻居入队
                            if (inArea(nextIndexI,nextIndexJ,grid.length,grid[0].length)
                                    && !isEnQueue[nextIndexI][nextIndexJ]
                                    && '1' == grid[nextIndexI][nextIndexJ]) {
                                queue.addLast(nextIndexI * grid[0].length + nextIndexJ);
                                isEnQueue[nextIndexI][nextIndexJ] = true;
                            }
                        }
                    }
                }
            }
        }
        return count;
    }

    public boolean inArea(int i, int j, int rows, int cols){
        return (i >= 0 && i < rows) && (j >= 0 && j < cols);
    }

    public static void main(String[] args) {
        Solution23 solution23 = new Solution23();
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}};
        char[][] errGrid = {{'1','0','1','1','0','1','1'}};
        System.err.println(solution23.numIslands(errGrid));
    }

}
