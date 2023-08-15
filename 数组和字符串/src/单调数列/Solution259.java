package 单调数列;

/**
 *
 * 如果数组是单调递增或单调递减的，那么它是 单调 的。
 *
 * 如果对于所有 i <= j，nums[i] <= nums[j]，那么数组 nums 是单调递增的。 如果对于所有 i <= j，nums[i]> = nums[j]，那么数组 nums 是单调递减的。
 *
 * 当给定的数组 nums 是单调数组时返回 true，否则返回 false。
 *
 * 示例1：
 * 输入：nums = [1,2,2,3]
 * 输出：true
 *
 * 示例2：
 * 输入：nums = [6,5,4,4]
 * 输出：true
 *
 * 示例3：
 * 输入：nums = [1,3,2]
 * 输出：false
 *
 * 提示：
 * 1 <= nums.length <= 105
 * -105 <= nums[i] <= 105
 *
 */
public class Solution259 {

    public boolean isMonotonic(int[] nums) {
        int n = nums.length;
        if (n == 1) {
            return true;
        }
        int i = 0, j = i + 1;
        while (j < n && nums[i] == nums[j]) {
            j++;
        }
        if (j == n) {
            return true;
        }
        boolean increment = nums[i] < nums[j] ? true : false;
        i = j;
        j = j + 1;
        if (increment) {
            // 存在自增
            while (j < n) {
                if (nums[i] > nums[j]) {
                    return false;
                }
                i++;
                j++;
            }
            return true;
        } else {
            // 存在自减
            while (j < n) {
                if (nums[i] < nums[j]) {
                    return false;
                }
                i++;
                j++;
            }
            return true;
        }
    }

}
