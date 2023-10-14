package 逐步求和得到正数的最小;

/**
 * 给你一个整数数组 nums 。你可以选定任意的 正数 startValue 作为初始值。
 * <p>
 * 你需要从左到右遍历 nums 数组，并将 startValue 依次累加上 nums 数组中的值。
 * <p>
 * 请你在确保累加和始终大于等于 1 的前提下，选出一个最小的 正数 作为 startValue 。
 * <p>
 * 示例1：
 * 输入：nums = [-3,2,-3,4,2]
 * 输出：5
 * 解释：如果你选择 startValue = 4，在第三次累加时，和小于 1 。
 * <p>
 * 示例2：
 * 输入：nums = [1,2]
 * 输出：1
 * 解释：最小的 startValue 需要是正数。
 * <p>
 * 示例3：
 * 输入：nums = [1,-2,-3]
 * 输出：5
 * <p>
 * 提示：
 * 1 <= nums.length <= 100
 * -100 <= nums[i] <= 100
 *
 * @author Garden
 * @date: 2023/10/14 14:33
 */
public class Solution301 {

    public int minStartValue(int[] nums) {
        int sum = 0, minSum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            minSum = Math.min(sum, minSum);
        }
        return 1 - minSum;
    }

    public static void main(String[] args) {
        Solution301 solution301 = new Solution301();
        System.out.println(solution301.minStartValue(new int[]{-3, 2, -3, 4, 2}));
    }

}
