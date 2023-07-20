package 环形子数组的最大和;

/**
 * 给定一个长度为 n 的环形整数数组 nums ，返回 nums 的非空 子数组 的最大可能和 。
 *
 * 环形数组 意味着数组的末端将会与开头相连呈环状。形式上， nums[i] 的下一个元素是 nums[(i + 1) % n] ， nums[i] 的前一个元素是 nums[(i - 1 + n) % n] 。
 *
 * 子数组 最多只能包含固定缓冲区 nums 中的每个元素一次。形式上，对于子数组 nums[i], nums[i + 1], ..., nums[j] ，不存在 i <= k1, k2 <= j 其中 k1 % n == k2 % n
 *
 * 示例1：
 * 输入：nums = [1,-2,3,-2]
 * 输出：3
 * 解释：从子数组 [3] 得到最大和 3
 *
 * 示例2：
 * 输入：nums = [5,-3,5]
 * 输出：10
 * 解释：从子数组 [5,5] 得到最大和 5 + 5 = 10
 *
 * 示例3：
 * 输入：nums = [3,-2,2,-3]
 * 输出：3
 * 解释：从子数组 [3] 和 [3,-2,2] 都可以得到最大和 3
 *
 * 提示：
 * n == nums.length
 * 1 <= n <= 3 * 104
 * -3 * 104 <= nums[i] <= 3 * 104
 *
 */
public class Solution233 {

    private static final int inf = 1 << 30;

    public int maxSubarraySumCircular(int[] nums) {
        // 定义最小前缀和、最大前缀和以及前缀和
        int pmin = 0, pmax = -inf, sum = 0;
        // 定义最小子数组和以及最大子数组和（答案）
        int smin = inf, smax = -inf;
        // 遍历数组
        for (int n : nums) {
            // 更新前缀和
            sum += n;
            // 更新最大子数组和（非环）
            smax = Math.max(smax, sum - pmin);
            // 更新最小子数组和（用于计算环状的最大子数组和）
            smin = Math.min(smin, sum - pmax);
            // 更新最小前缀和
            pmin = Math.min(pmin, sum);
            // 更新最大前缀和
            pmax = Math.max(pmax, sum);
        }
        // 从非环的最大子数组和与环状的最大子数组和（前缀和-最小子数组和）中选择最大
        return Math.max(smax, sum - smin);
    }

}
