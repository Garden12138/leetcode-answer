package 使数组中所有元素都等于零;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * 给你一个非负整数数组 nums 。在一步操作中，你必须：
 * 选出一个正整数 x ，x 需要小于或等于 nums 中 最小 的 非零 元素。
 * nums 中的每个正整数都减去 x。
 * 返回使 nums 中所有元素都等于 0 需要的 最少 操作数。
 *
 * 示例1：
 * 输入：nums = [1,5,0,3,5]
 * 输出：3
 * 解释：
 * 第一步操作：选出 x = 1 ，之后 nums = [0,4,0,2,4] 。
 * 第二步操作：选出 x = 2 ，之后 nums = [0,2,0,0,2] 。
 * 第三步操作：选出 x = 2 ，之后 nums = [0,0,0,0,0] 。
 *
 * 示例2：
 * 输入：nums = [0]
 * 输出：0
 * 解释：nums 中的每个元素都已经是 0 ，所以不需要执行任何操作。
 *
 * 提示：
 * 1 <= nums.length <= 100
 * 0 <= nums[i] <= 100
 *
 * @author Garden
 * @date: 2023/3/28 20:51
 */
public class Solution118 {

    public int minimumOperations(int[] nums) {
        int res = 0;
        // 先排序，将升序的非零元素入列
        Arrays.sort(nums);
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (num != 0) {
                deque.addLast(num);
            }
        }
        // 队首出列，遍历此次剩余元素，将每个元素减去队首，将大于零的元素入列
        while (!deque.isEmpty()) {
            int num = deque.pollFirst();
            int size = deque.size();
            res++;
            for (int i = 0; i < size; i++) {
                int e = deque.pollFirst() - num;
                if (e > 0) {
                    deque.addLast(e);
                }
            }
        }
        return res;
    }

}
