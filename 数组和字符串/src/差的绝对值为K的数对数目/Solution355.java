package 差的绝对值为K的数对数目;

import java.util.Arrays;

/**
 *
 * 给你一个整数数组 nums 和一个整数 k ，请你返回数对 (i, j) 的数目，满足 i < j 且 |nums[i] - nums[j]| == k 。
 *
 * |x| 的值定义为：
 *
 * 如果 x >= 0 ，那么值为 x 。
 * 如果 x < 0 ，那么值为 -x 。
 *
 * 示例1：
 * 输入：nums = [1,2,2,1], k = 1
 * 输出：4
 * 解释：差的绝对值为 1 的数对为：
 * - [1,2,2,1]
 * - [1,2,2,1]
 * - [1,2,2,1]
 * - [1,2,2,1]
 *
 * 示例2：
 * 输入：nums = [1,3], k = 3
 * 输出：0
 * 解释：没有任何数对差的绝对值为 3 。
 *
 * 示例3：
 * 输入：nums = [3,2,1,5,4], k = 2
 * 输出：3
 * 解释：差的绝对值为 2 的数对为：
 * - [3,2,1,5,4]
 * - [3,2,1,5,4]
 * - [3,2,1,5,4]
 *
 * 提示：
 * 1 <= nums.length <= 200
 * 1 <= nums[i] <= 100
 * 1 <= k <= 99
 *
 * @author Garden
 * @date: 2023/12/7 09:54
 */
public class Solution355 {

    public int countKDifference(int[] nums, int k) {
        int ans = 0, n = nums.length;
        Arrays.sort(nums);
        for (int i = 0; i < n - 1; i++) {
           int j = i + 1;
           while (j < n) {
               int abs = nums[j] - nums[i];
               if (abs > k) {
                   break;
               } else if (abs == k) {
                   ans++;
                   j++;
               } else {
                   j++;
               }
           }
        }
        return ans;
    }

}
