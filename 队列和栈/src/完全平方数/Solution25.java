package 完全平方数;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

/**
 * 给定正整数 n，找到若干个完全平方数（比如 1, 4, 9, 16, ...）使得它们的和等于 n。你需要让组成和的完全平方数的个数最少。
 *
 * 示例1：
 * 输入: n = 12
 * 输出: 3
 * 解释: 12 = 4 + 4 + 4.
 *
 * 示例2：
 * 输入: n = 13
 * 输出: 2
 * 解释: 13 = 4 + 9.
 *
 * Created by Garden on 2020/8/31.
 */
public class Solution25 {

    public int numSquares(int n) {
        //使用广度优先搜索查找，邻居（即状态）为出队元素值 + 当前完全平方数（如，1 * 1）
        //队首出队，深度递增，若邻居小于等于n，则判断邻居是否等于n,是则返回深度，若邻居小于n入队（入队节点未搜索过）

        //已搜索辅助集合
        Set<Integer> seen = new HashSet<>();
        //辅助队列
        Queue<Integer> queue = new LinkedList<>();
        //初始化
        queue.add(0);
        seen.add(0);
        int deep = 0;

        //广度优先搜索
        while (!queue.isEmpty()) {
            deep++;
            int size = queue.size();
            System.err.println("for before size：" + size);
            for (int i = 0; i < size; i++) {
                System.err.println("for after size：" + queue.size());
                Integer curr = queue.poll();
                for (int j = 1; j * j + curr <= n; j++) {
                    int neighbor = j * j + curr;
                    if (neighbor == n) {
                        return deep;
                    }
                    if (neighbor < n && !seen.contains(neighbor)) {
                        queue.add(neighbor);
                        seen.add(neighbor);
                    }
                }
            }
        }
        return deep;
    }

    public static void main(String[] args) {
        Solution25 solution25 = new Solution25();
        System.err.println(solution25.numSquares(12));
    }

}
