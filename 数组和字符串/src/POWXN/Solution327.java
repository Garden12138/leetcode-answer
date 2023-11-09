package POWXN;

/**
 * 实现 pow(x, n) ，即计算 x 的整数 n 次幂函数（即，xn ）。
 *
 * 示例1：
 * 输入：x = 2.00000, n = 10
 * 输出：1024.00000
 *
 * 示例2：
 * 输入：x = 2.10000, n = 3
 * 输出：9.26100
 *
 * 示例3：
 * 输入：x = 2.00000, n = -2
 * 输出：0.25000
 * 解释：2-2 = 1/22 = 1/4 = 0.25
 *
 * 提示：
 * -100.0 < x < 100.0
 * -231 <= n <= 231-1
 * n 是一个整数
 * 要么 x 不为零，要么 n > 0 。
 * -104 <= xn <= 104
 *
 * @author Garden
 * @date: 2023/11/9 09:38
 */
public class Solution327 {

    public double myPow(double x, int n) {
        /**
         * 递归 + 二分
         * 2^5 => 2^2 * 2^2 * 2^1
         * 2^2 => 2^1 * 2^1 * 2^0
         */
        if (n == 0) {
            return 1;
        }
        if (n == 1) {
            return x;
        }
        if (n == -1) {
            return  1 / x;
        }
        double half = myPow(x, n / 2);
        double rest = myPow(x, n % 2);
        return half * half * rest;
    }

    public static void main(String[] args) {
        Solution327 solution327 = new Solution327();
        System.out.println(solution327.myPow(2.00000, 10));
    }

}


