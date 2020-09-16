package 图像渲染;

import java.util.LinkedList;

/**
 * 有一幅以二维整数数组表示的图画，每一个整数表示该图画的像素值大小，数值在 0 到 65535 之间。
 * 给你一个坐标 (sr, sc) 表示图像渲染开始的像素值（行 ，列）和一个新的颜色值 newColor，让你重新上色这幅图像。
 * 为了完成上色工作，从初始坐标开始，记录初始坐标的上下左右四个方向上像素值与初始坐标相同的相连像素点，接着再记录这四个方向上符合条件的像素点与他们对应四个方向上像素值与初始坐标相同的相连像素点，……，重复该过程。将所有有记录的像素点的颜色值改为新的颜色值。
 * 最后返回经过上色渲染后的图像。
 * <p>
 * 示例1：
 * 输入:
 * image = [[1,1,1],[1,1,0],[1,0,1]]
 * sr = 1, sc = 1, newColor = 2
 * 输出: [[2,2,2],[2,2,0],[2,0,1]]
 * 解析:
 * 在图像的正中间，(坐标(sr,sc)=(1,1)),
 * 在路径上所有符合条件的像素点的颜色都被更改成2。
 * 注意，右下角的像素没有更改为2，
 * 因为它不是在上下左右四个方向上与初始点相连的像素点。
 * <p>
 * Created by Garden on 2020/9/16.
 */
public class Solution33 {

    public int[][] floodFill(int[][] image, int sr, int sc, int newColor) {
        //使用广度优先搜索（BFS）
        //将目标像素作为起点，
        // 将未访问即未进入队列且元素值为指定值的索引（初始节点）入队（入队后必须记录已入队列状态），
        // 若队列不为空，则出队且出队索引的邻居（未越界，未进入队列，元素值为指定值）入队

        //判空
        if (0 == image.length) {
            return image;
        }
        //辅助数组，存储索引邻居偏移量，如顺时针顺序，上，右，下，左
        int[][] indexOffset = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};
        //辅助数组，记录入队索引的状态为已进入队列
        boolean[][] isEnQueue = new boolean[image.length][image[0].length];
        //声明队列
        LinkedList<Integer> queue = new LinkedList<>();
        //指定值
        int target = image[sr][sc];
        int i = sr;
        int j = sc;

        //连续面积根节点
        if (!isEnQueue[i][j] && target == image[i][j]) {
            //根节点索引（使用 i * 列数 + j的数据格式存储，便于出队后可通过做除或取模获取索引i,j）入队
            queue.addLast(i * image[0].length + j);
            //记录该节点已进入队列
            isEnQueue[i][j] = true;
            //渲染像素
            image[i][j] = newColor;
            //开始使用辅助队列进行广度优先搜索
            while (!queue.isEmpty()) {
                //出队,获取出队索引
                int currIndex = queue.removeFirst();
                int currIndexI = currIndex / image[0].length;
                int currIndexJ = currIndex % image[0].length;
                //根据当前出队索引的邻居偏移量，获取邻居索引入队
                for (int k = 0; k < indexOffset.length; k++) {
                    int nextIndexI = currIndexI + indexOffset[k][0];
                    int nextIndexJ = currIndexJ + indexOffset[k][1];
                    //未出界，未进入过队列，元素值为1的邻居入队
                    if (inArea(nextIndexI, nextIndexJ, image.length, image[0].length)
                            && !isEnQueue[nextIndexI][nextIndexJ]
                            && target == image[nextIndexI][nextIndexJ]) {
                        queue.addLast(nextIndexI * image[0].length + nextIndexJ);
                        isEnQueue[nextIndexI][nextIndexJ] = true;
                        //渲染像素
                        image[nextIndexI][nextIndexJ] = newColor;
                    }
                }
            }
        }
        return image;
    }

    public boolean inArea(int i, int j, int rows, int cols) {
        return (i >= 0 && i < rows) && (j >= 0 && j < cols);
    }

    public static void main(String[] args) {
        Solution33 solution33 = new Solution33();
        int[][] res = solution33.floodFill(new int[][]{{1, 1, 1}, {1, 1, 0}, {1, 0, 1}}, 1, 1, 2);
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res.length; j++) {
                System.err.print(res[i][j] + " ");
            }
            System.err.println();
        }
    }

}
