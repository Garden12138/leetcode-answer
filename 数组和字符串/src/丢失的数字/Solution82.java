package 丢失的数字;

import 加一.Solution81;

/**
 * 丢失的数字
 * <p>
 * 给定一个包含 [0, n]中n个数的数组 nums ，找出 [0, n] 这个范围内没有出现在数组中的那个数。
 * 示例1：
 * 输入：nums = [3,0,1]
 * 输出：2
 * 解释：n = 3，因为有 3 个数字，所以所有的数字都在范围 [0,3] 内。2 是丢失的数字，因为它没有出现在 nums 中
 * <p>
 * 示例2：
 * 输入：nums = [0,1]
 * 输出：2
 * 解释：n = 2，因为有 2 个数字，所以所有的数字都在范围 [0,2] 内。2 是丢失的数字，因为它没有出现在 nums 中
 * <p>
 * 示例3：
 * 输入：nums = [9,6,4,2,3,5,7,0,1]
 * 输出：8
 * 解释：n = 9，因为有 9 个数字，所以所有的数字都在范围 [0,9] 内。8 是丢失的数字，因为它没有出现在 nums 中。
 * <p>
 * 示例4：
 * 输入：nums = [0]
 * 输出：1
 * 解释：n = 1，因为有 1 个数字，所以所有的数字都在范围 [0,1] 内。1 是丢失的数字，因为它没有出现在 nums 中
 * <p>
 * 提示：
 * n == nums.length
 * 1 <= n <= 104
 * 0 <= nums[i] <= n
 * nums 中的所有数字都 独一无二
 *
 * 解题思路：因数组元素取值范围在下标范围之内且每个元素都是独立的，所以缺少的元素=下标元素-数组元素
 *
 * @author Garden
 * @date: 2023/2/14 22:40
 */
public class Solution82 {

    public int missingNumber(int[] nums) {
        int elementSum = 0;
        int indexSum = nums.length;
        for (int i = 0; i < nums.length; i++) {
            // 计算数组元素之和
            elementSum += nums[i];
            // 计算下标之和
            indexSum += i;
        }
        // 下标之和减去数组元素之和等于缺少的元素
        return indexSum - elementSum;
    }

    public static void main(String[] args) {
        Solution82 solution82 = new Solution82();

        int res1 = solution82.missingNumber(new int[]{3, 0, 1});
        System.out.println("3,0,1:" + res1);

        int res2 = solution82.missingNumber(new int[]{0, 1});
        System.out.println("0,1:" + res2);

        int res3 = solution82.missingNumber(new int[]{9, 6, 4, 2, 3, 5, 7, 0, 1});
        System.out.println("9,6,4,2,3,5,7,0,1:" + res3);

        int res4 = solution82.missingNumber(new int[]{0});
        System.out.println("0:" + res4);

    }

}
