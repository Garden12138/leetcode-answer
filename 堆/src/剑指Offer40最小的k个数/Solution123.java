package 剑指Offer40最小的k个数;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * 输入整数数组 arr ，找出其中最小的 k 个数。例如，输入4、5、1、6、2、7、3、8这8个数字，则最小的4个数字是1、2、3、4。
 *
 * 示例1：
 * 输入：arr = [3,2,1], k = 2
 * 输出：[1,2] 或者 [2,1]
 *
 * 示例2：
 * 输入：arr = [0,1,2,1], k = 1
 * 输出：[0]
 *
 * 限制：
 * 0 <= k <= arr.length <= 10000
 * 0 <= arr[i] <= 10000
 *
 * @author Garden
 * @date: 2023/4/2 21:52
 */
public class Solution123 {

    public int[] getLeastNumbers(int[] arr, int k) {
        int[] nums = new int[k];
        // 维护定长k的优先队列（最大堆）
        Queue<Integer> queue = new PriorityQueue<>(((o1, o2) -> -o1.compareTo(o2)));
        for (int i = 0; i < arr.length; i++) {
            queue.offer(arr[i]);
            if (queue.size() > k) {
                queue.poll();
            }
        }
        int index = 0;
        while (!queue.isEmpty()) {
            nums[index++] = queue.poll();
        }
        return nums;
    }

}
