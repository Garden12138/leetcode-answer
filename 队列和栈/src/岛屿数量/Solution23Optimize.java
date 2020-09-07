package 岛屿数量;

import java.util.LinkedList;

/**
 * 优化版本
 * 1.使用深度优先搜索（DFS）
 * Created by Garden on 2020-09-07
 */
public class Solution23Optimize {

    //辅助数组，存储索引邻居偏移量，如顺时针顺序，上，右，下，左
    int[][] indexOffset = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};

    //辅助数组，记录入队索引的状态为已进入队列
    boolean[][] isEnQueue;

    char[][] grid;

    public int numIslands(char[][] grid) {
        //使用广度优先搜索（BFS）
        //循环遍历二维数组，选择未访问即未进入队列且元素值为1的索引（根结点）进行递归遍历搜索
        //递归遍历搜索：记录当前索引为已访问，获取当前索引邻居索引，邻居索引若符合条件（未越界，未访问，元素值为1）则递归

        //判空
        if (0 == grid.length) {
            return 0;
        }
        this.isEnQueue = new boolean[grid.length][grid[0].length];
        this.grid = grid;
        //连续面积数量（岛屿数量）
        int count = 0;
        //循环遍历二维数组
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                //连续面积根节点
                if (!isEnQueue[i][j] && '1' == grid[i][j]) {
                    //递增连续面积数量
                    count++;
                    //递归
                    dfs(i,j);
                }
            }
        }
        return count;
    }

    public void dfs(int i, int j){
        this.isEnQueue[i][j] = true;
        for (int k = 0; k < this.indexOffset.length; k++) {
            int nextIndexI = i + this.indexOffset[k][0];
            int nextIndexJ = j + this.indexOffset[k][1];
            //未出界，未访问，元素值为1的邻居递归
            if (inArea(nextIndexI,nextIndexJ,this.grid.length,this.grid[0].length)
                    && !this.isEnQueue[nextIndexI][nextIndexJ]
                    && '1' == this.grid[nextIndexI][nextIndexJ]) {
                dfs(nextIndexI,nextIndexJ);
            }
        }
    }

    public boolean inArea(int i, int j, int rows, int cols){
        return (i >= 0 && i < rows) && (j >= 0 && j < cols);
    }

    public static void main(String[] args) {
        Solution23Optimize solution23Optimize = new Solution23Optimize();
        char[][] grid = {
                {'1', '1', '0', '0', '0'},
                {'1', '1', '0', '0', '0'},
                {'0', '0', '1', '0', '0'},
                {'0', '0', '0', '1', '1'}};
        char[][] errGrid = {{'1','0','1','1','0','1','1'}};
        System.err.println(solution23Optimize.numIslands(errGrid));
    }

}
