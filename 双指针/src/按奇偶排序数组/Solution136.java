package 按奇偶排序数组;

/**
 * 给你一个整数数组 nums，将 nums 中的的所有偶数元素移动到数组的前面，后跟所有奇数元素。
 * <p>
 * 返回满足此条件的 任一数组 作为答案。
 * <p>
 * 示例1：
 * 输入：nums = [3,1,2,4]
 * 输出：[2,4,3,1]
 * 解释：[4,2,3,1]、[2,4,1,3] 和 [4,2,1,3] 也会被视作正确答案。
 * <p>
 * 示例2：
 * 输入：nums = [0]
 * 输出：[0]
 * <p>
 * 提示：
 * 1 <= nums.length <= 5000
 * 0 <= nums[i] <= 5000
 *
 * @author Garden
 * @date: 2023/4/15 09:19
 */
public class Solution136 {

    public int[] sortArrayByParity(int[] nums) {
        int n = nums.length;
        if (n < 2) {
            return nums;
        }
        int i = 0, j = n - 1, tmp;
        while (i < j) {
            while (i < j && nums[i] % 2 == 0) {
                i++;
            }
            while (i < j && nums[j] % 2 != 0) {
                j--;
            }
            if (i < j) {
                tmp = nums[i];
                nums[i] = nums[j];
                nums[j] = tmp;
                i++;
                j--;
            }
        }
        return nums;
    }

}
