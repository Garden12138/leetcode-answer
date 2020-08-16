package 数组拆分I;

import java.util.Arrays;

/**
 * 给定长度为 2n 的数组, 你的任务是将这些数分成 n 对, 例如 (a1, b1), (a2, b2), ..., (an, bn) ，使得从1 到 n 的 min(ai, bi) 总和最大
 * 示例1：
 * 输入: [1,4,3,2]
 * 输出: 4
 * 解释: n 等于 2, 最大总和为 4 = min(1, 2) + min(3, 4).
 * Created by Garden on 2020-08-16 12:07
 */
public class Solution12 {

    public int arrayPairSum(int[] nums) {
        //排序，因min(ai,bi)总和最大，故ai与bi之间的差距最小，有序数组相邻元素差距最小
        //如（1，2）与（1，999）,虽然min都取1，但是999失去作为最小值的匹配，故min(1,2)之和会小于min(1,999)之和
        Arrays.sort(nums);
        //求min(ai,bi)之和
        int sum = 0;
        for (int i = 0; i < nums.length; i += 2) {
            sum += nums[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        Solution12 solution12 = new Solution12();
        System.err.println(solution12.arrayPairSum(new int[]{1,4,3,2}));
    }

}
