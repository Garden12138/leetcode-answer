package 最后一块石头的重量;

import java.util.*;

/**
 * 有一堆石头，每块石头的重量都是正整数。
 *
 * 每一回合，从中选出两块 最重的 石头，然后将它们一起粉碎。假设石头的重量分别为 x 和 y，且 x <= y。那么粉碎的可能结果如下：
 *
 *     如果 x == y，那么两块石头都会被完全粉碎；
 *     如果 x != y，那么重量为 x 的石头将会完全粉碎，而重量为 y 的石头新重量为 y-x。
 *
 * 最后，最多只会剩下一块石头。返回此石头的重量。如果没有石头剩下，就返回 0。
 *
 * 示例：
 * 输入：[2,7,4,1,8,1]
 * 输出：1
 * 解释：
 * 先选出 7 和 8，得到 1，所以数组转换为 [2,4,1,1,1]，
 * 再选出 2 和 4，得到 2，所以数组转换为 [2,1,1,1]，
 * 接着是 2 和 1，得到 1，所以数组转换为 [1,1,1]，
 * 最后选出 1 和 1，得到 0，最终数组转换为 [1]，这就是最后剩下那块石头的重量。
 *
 * 提示：
 * 1 <= stones.length <= 30
 * 1 <= stones[i] <= 1000
 *
 * @author Garden
 * @date: 2023/3/29 20:10
 */
public class Solution119 {

    public int lastStoneWeight(int[] stones) {
        // 使用优先队列将数组元素入列
        Queue<Integer> queue = new PriorityQueue<>((o1,o2) -> -o1.compareTo(o2));
        for (int i = 0; i < stones.length ; i++) {
            queue.offer(stones[i]);
        }
        // 遍历队列，若队长大于1，跳出遍历，否则依次弹出两个栈顶，将最大栈顶与次大栈顶大于零的差值入队
        while (queue.size() > 1) {
            int y = queue.poll();
            int x = queue.poll();
            int yx = y - x;
            if (yx > 0) {
                queue.offer(yx);
            }
        }
        return queue.isEmpty() ? 0 : queue.poll();
    }

}
