package 数组的度;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * 给定一个非空且只包含非负数的整数数组 nums，数组的 度 的定义是指数组里任一元素出现频数的最大值。
 * <p>
 * 你的任务是在 nums 中找到与 nums 拥有相同大小的度的最短连续子数组，返回其长度。
 * <p>
 * 示例1：
 * 输入：nums = [1,2,2,3,1]
 * 输出：2
 * 解释：
 * 输入数组的度是 2 ，因为元素 1 和 2 的出现频数最大，均为 2 。
 * 连续子数组里面拥有相同度的有如下所示：
 * [1, 2, 2, 3, 1], [1, 2, 2, 3], [2, 2, 3, 1], [1, 2, 2], [2, 2, 3], [2, 2]
 * 最短连续子数组 [2, 2] 的长度为 2 ，所以返回 2
 * <p>
 * 示例2：
 * 输入：nums = [1,2,2,3,1,4,2]
 * 输出：6
 * 解释：
 * 数组的度是 3 ，因为元素 2 重复出现 3 次。
 * 所以 [2,2,3,1,4,2] 是最短子数组，因此返回 6 。
 * <p>
 * 提示：
 * nums.length 在 1 到 50,000 范围内。
 * nums[i] 是一个在 0 到 49,999 范围内的整数。
 *
 * @author Garden
 * @date: 2023/10/27 16:21
 */
public class Solution314 {

    public int findShortestSubArray(int[] nums) {
        int n = nums.length, maxCount = 0, minLen = 0;
        Map<Integer, int[]> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            // 记录每个数第一次出现的索引以及出现总次数
            int[] v = map.get(nums[i]);
            if (null == v) {
                v = new int[]{i, 1};
                map.put(nums[i], v);
            } else {
                v[1]++;
            }
            // 找出当前最大出现总次数以及最小长度
            if (v[1] > maxCount) {
                maxCount = v[1];
                minLen = i - v[0] + 1;
            } else if (v[1] == maxCount) {
                minLen = Math.min(minLen, i - v[0] + 1);
            }
        }
        return minLen;
    }

    public static void main(String[] args) {
        Solution314 solution314 = new Solution314();
        System.out.println(solution314.findShortestSubArray(new int[]{1, 2, 2, 3, 1, 4, 2}));
        System.out.println(solution314.findShortestSubArray(new int[]{1, 2, 2, 3, 1}));
    }

}
