package LCR161连续天数的最高销售额;

/**
 *
 * 某公司每日销售额记于整数数组 sales，请返回所有 连续 一或多天销售额总和的最大值。
 *
 * 要求实现时间复杂度为 O(n) 的算法。
 *
 * 示例1：
 * 输入：sales = [-2,1,-3,4,-1,2,1,-5,4]
 * 输出：6
 * 解释：[4,-1,2,1] 此连续四天的销售总额最高，为 6
 *
 * 示例2：
 * 输入：sales = [5,4,-1,7,8]
 * 输出：23
 * 解释：[5,4,-1,7,8] 此连续五天的销售总额最高，为 23。
 *
 * 提示：
 * 1 <= arr.length <= 10^5
 * -100 <= arr[i] <= 100
 *
 * @author Garden
 * @date: 2023/12/13 09:56
 */
public class Solution361 {

    public int maxSales(int[] sales) {
        int n = sales.length, max = sales[0];
        int[] dp = new int[n];
        dp[0] = sales[0];
        for (int i = 1; i < n; i++) {
            dp[i] = Math.max(dp[i - 1] + sales[i], sales[i]);
            max = Math.max(max, dp[i]);
        }
        return max;
    }

}
