package 最长奇偶子数组;

/**
 * 给你一个下标从 0 开始的整数数组 nums 和一个整数 threshold 。
 * <p>
 * 请你从 nums 的子数组中找出以下标 l 开头、下标 r 结尾 (0 <= l <= r < nums.length) 且满足以下条件的 最长子数组
 * <p>
 * nums[l] % 2 == 0
 * 对于范围 [l, r - 1] 内的所有下标 i ，nums[i] % 2 != nums[i + 1] % 2
 * 对于范围 [l, r] 内的所有下标 i ，nums[i] <= threshold
 * <p>
 * 以整数形式返回满足题目要求的最长子数组的长度。
 * <p>
 * 注意：子数组 是数组中的一个连续非空元素序列。
 * <p>
 * 示例1：
 * 输入：nums = [3,2,5,4], threshold = 5
 * 输出：3
 * 解释：在这个示例中，我们选择从 l = 1 开始、到 r = 3 结束的子数组 => [2,5,4] ，满足上述条件。
 * 因此，答案就是这个子数组的长度 3 。可以证明 3 是满足题目要求的最大长度。
 * <p>
 * 示例2：
 * 输入：nums = [1,2], threshold = 2
 * 输出：1
 * 解释：
 * 在这个示例中，我们选择从 l = 1 开始、到 r = 1 结束的子数组 => [2] 。
 * 该子数组满足上述全部条件。可以证明 1 是满足题目要求的最大长度。
 * <p>
 * 示例3：
 * 输入：nums = [2,3,4,5], threshold = 4
 * 输出：3
 * 解释：
 * 在这个示例中，我们选择从 l = 0 开始、到 r = 2 结束的子数组 => [2,3,4] 。
 * 该子数组满足上述全部条件。
 * 因此，答案就是这个子数组的长度 3 。可以证明 3 是满足题目要求的最大长度。
 * <p>
 * 提示：
 * 1 <= nums.length <= 100
 * 1 <= nums[i] <= 100
 * 1 <= threshold <= 100
 *
 * @author Garden
 * @date: 2023/11/16 14:31
 */
public class Solution334 {

    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int ans = 0, n = nums.length;
        for (int i = 0; i < n; ) {
            if (nums[i] % 2 == 0 && nums[i] <= threshold) {
                int l = i;
                while (l <= n - 1) {
                    boolean lt = l == n - 1 ? true : nums[l + 1] <= threshold;
                    boolean ne = l == n - 1 ? true : nums[l] % 2 != nums[l + 1] % 2;
                    if (lt && ne) {
                        if (l == n - 1) {
                            ans = Math.max(ans, l - i + 1);
                            i = l + 1;
                        }
                        l++;
                    } else {
                        ans = Math.max(ans, l - i + 1);
                        i = l + 1;
                        break;
                    }
                }
            } else {
                i++;
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution334 solution334 = new Solution334();
        System.out.println(solution334.longestAlternatingSubarray(new int[]{3, 2, 5, 4}, 5));
        System.out.println(solution334.longestAlternatingSubarray(new int[]{1, 2}, 2));
        System.out.println(solution334.longestAlternatingSubarray(new int[]{2, 3, 4, 5}, 4));
        System.out.println(solution334.longestAlternatingSubarray(new int[]{4, 10, 3}, 10));
    }

}
