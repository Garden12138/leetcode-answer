package 寻找峰值;

/**
 * 峰值元素是指其值严格大于左右相邻值的元素。
 * <p>
 * 给你一个整数数组 nums，找到峰值元素并返回其索引。数组可能包含多个峰值，在这种情况下，返回 任何一个峰值 所在位置即可。
 * <p>
 * 你可以假设 nums[-1] = nums[n] = -∞ 。
 * <p>
 * 你必须实现时间复杂度为 O(log n) 的算法来解决此问题。
 * <p>
 * 示例1：
 * 输入：nums = [1,2,3,1]
 * 输出：2
 * 解释：3 是峰值元素，你的函数应该返回其索引 2。
 * <p>
 * 示例2：
 * 输入：nums = [1,2,1,3,5,6,4]
 * 输出：1 或 5
 * 解释：你的函数可以返回索引 1，其峰值元素为 2；
 * 或者返回索引 5， 其峰值元素为 6。
 * 提示：
 * 1 <= nums.length <= 1000
 * -231 <= nums[i] <= 231 - 1
 * 对于所有有效的 i 都有 nums[i] != nums[i + 1]
 *
 * @author Garden
 * @date: 2023/10/22 14:21
 */
public class Solution309 {

    public int findPeakElement(int[] nums) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < n; i++) {
            boolean left = i == 0 ? true : nums[i - 1] < nums[i];
            boolean right = i == n - 1 ? true : nums[i] > nums[i + 1];
            if (left && right) {
                ans = i;
                break;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution309 solution309 = new Solution309();
        System.out.println(solution309.findPeakElement(new int[]{1, 2, 3, 1}));
        System.out.println(solution309.findPeakElement(new int[]{1}));
        System.out.println(solution309.findPeakElement(new int[]{1,2}));
    }

}
