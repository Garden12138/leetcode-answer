package 满足不等式的最大值;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 给你一个数组 points 和一个整数 k 。数组中每个元素都表示二维平面上的点的坐标，并按照横坐标 x 的值从小到大排序。也就是说 points[i] = [xi, yi] ，并且在 1 <= i < j <= points.length 的前提下， xi < xj 总成立。
 *
 * 请你找出 yi + yj + |xi - xj| 的 最大值，其中 |xi - xj| <= k 且 1 <= i < j <= points.length。
 *
 * 题目测试数据保证至少存在一对能够满足 |xi - xj| <= k 的点。
 *
 * 示例1：
 * 输入：points = [[1,3],[2,0],[5,10],[6,-10]], k = 1
 * 输出：4
 * 解释：前两个点满足 |xi - xj| <= 1 ，代入方程计算，则得到值 3 + 0 + |1 - 2| = 4 。第三个和第四个点也满足条件，得到值 10 + -10 + |5 - 6| = 1 。
 * 没有其他满足条件的点，所以返回 4 和 1 中最大的那个。
 *
 * 示例2：
 * 输入：points = [[0,0],[3,0],[9,2]], k = 3
 * 输出：3
 * 解释：只有前两个点满足 |xi - xj| <= 3 ，代入方程后得到值 0 + 0 + |0 - 3| = 3 。
 *
 * 提示：
 * 2 <= points.length <= 10^5
 * points[i].length == 2
 * -10^8 <= points[i][0], points[i][1] <= 10^8
 * 0 <= k <= 2 * 10^8
 * 对于所有的1 <= i < j <= points.length ，points[i][0] < points[j][0] 都成立。也就是说，xi 是严格递增的。
 *
 */
public class Solution234 {

    public int findMaxValueOfEquation(int[][] points, int k) {
        // yi + yj + |xi - xj| = yi + yj + xj - xi = (yi - xi) + (xj + yj)
        int res = Integer.MIN_VALUE;
        // 0存储y - x 1存储x
        Deque<int[]> q = new ArrayDeque<>();
        for (int[] p : points) {
            int x = p[0], y = p[1];
            while (!q.isEmpty() && x - q.peekFirst()[1] > k) {
                // 不符合则出队
                q.pollFirst();
            }
            if (!q.isEmpty()) {
                // 符合则取最值
                res = Math.max(res, x + y + q.peekFirst()[0]);
            }
            // 入队前将小于当前坐标的队尾元素出队
            while (!q.isEmpty() && y - x > q.peekLast()[0]) {
                q.pollLast();
            }
            q.offer(new int[]{y - x, x});
        }
        return res;
    }

}
