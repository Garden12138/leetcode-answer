package 数组中不等三元组的数目;

import java.util.HashMap;
import java.util.Map;

/**
 * 给你一个下标从 0 开始的正整数数组 nums 。请你找出并统计满足下述条件的三元组 (i, j, k) 的数目：
 * <p>
 * 0 <= i < j < k < nums.length
 * nums[i]、nums[j] 和 nums[k] 两两不同 。
 * 换句话说：nums[i] != nums[j]、nums[i] != nums[k] 且 nums[j] != nums[k] 。
 * 返回满足上述条件三元组的数目。
 * <p>
 * 示例1：
 * 输入：nums = [4,4,2,4,3]
 * 输出：3
 * 解释：下面列出的三元组均满足题目条件：
 * - (0, 2, 4) 因为 4 != 2 != 3
 * - (1, 2, 4) 因为 4 != 2 != 3
 * - (2, 3, 4) 因为 2 != 4 != 3
 * 共计 3 个三元组，返回 3 。
 * 注意 (2, 0, 4) 不是有效的三元组，因为 2 > 0 。
 * <p>
 * 示例2：
 * 输入：nums = [1,1,1,1,1]
 * 输出：0
 * 解释：不存在满足条件的三元组，所以返回 0 。
 * <p>
 * 提示：
 * 3 <= nums.length <= 100
 * 1 <= nums[i] <= 1000
 *
 * @author Garden
 * @date: 2023/10/11 11:07
 */
public class Solution298 {

    public int unequalTriplets(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int v : nums) {
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
        }
        int ans = 0, a = 0;
        int n = nums.length;
        for (int b : cnt.values()) {
            int c = n - a - b;
            // 数学公式可得：左边元素总和 * 当前元素总和 * 右边元素总和
            ans += a * b * c;
            a += b;
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution298 solution298 = new Solution298();
        System.out.println(solution298.unequalTriplets(new int[]{1, 3, 1, 2, 4}));
    }

}
