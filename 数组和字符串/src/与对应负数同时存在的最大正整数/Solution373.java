package 与对应负数同时存在的最大正整数;

import java.util.Arrays;

/**
 * 给你一个 不包含 任何零的整数数组 nums ，找出自身与对应的负数都在数组中存在的最大正整数 k 。
 * <p>
 * 返回正整数 k ，如果不存在这样的整数，返回 -1 。
 * <p>
 * 示例1：
 * 输入：nums = [-1,2,-3,3]
 * 输出：3
 * 解释：3 是数组中唯一一个满足题目要求的 k 。
 * <p>
 * 示例2：
 * 输入：nums = [-1,10,6,7,-7,1]
 * 输出：7
 * 解释：数组中存在 1 和 7 对应的负数，7 的值更大。
 * <p>
 * 示例3：
 * 输入：nums = [-10,8,6,7,-2,-3]
 * 输出：-1
 * 解释：不存在满足题目要求的 k ，返回 -1 。
 * <p>
 * 提示：
 * 1 <= nums.length <= 1000
 * -1000 <= nums[i] <= 1000
 * nums[i] != 0
 *
 * @author Garden
 * @date: 2023/12/25 09:48
 */
public class Solution373 {

    public int findMaxK(int[] nums) {
        int ans = -1;
        Arrays.sort(nums);
        if (nums[0] > 0) {
            return ans;
        }
        int i = 0, j = nums.length - 1;
        while (i < j && nums[i] < 0) {
            int e = Math.abs(nums[i]);
            if (e == nums[j]) {
                ans = nums[j];
                return ans;
            } else if (e > nums[j]) {
                i++;
            } else {
                j--;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution373 solution373 = new Solution373();
        System.out.println(solution373.findMaxK(new int[]{-1, 10, 6, 7, -7, 1}));
    }

}
