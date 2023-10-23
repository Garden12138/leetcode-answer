package x的平方根;

/**
 * 给你一个非负整数 x ，计算并返回 x 的 算术平方根 。
 *
 * 由于返回类型是整数，结果只保留 整数部分 ，小数部分将被 舍去 。
 *
 * 注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。
 *
 * 示例1：
 * 输入：x = 4
 * 输出：2
 *
 * 示例2：
 * 输入：x = 8
 * 输出：2
 * 解释：8 的算术平方根是 2.82842..., 由于返回类型是整数，小数部分将被舍去。
 *
 * 提示：
 * 0 <= x <= 231 - 1
 *
 * @author Garden
 * @date: 2023/10/23 15:36
 */
public class Solution310 {

    public int mySqrt(int x) {
        int ans = -1, l = 0, r = x;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            long v = (long) mid * mid;
            if (v <= x) {
                ans = mid;
                l = mid + 1;
            } else {
                r = mid - 1;
            }
        }
        return ans;
    }

}
