package 购买两块巧克力;

/**
 * 给你一个整数数组 prices ，它表示一个商店里若干巧克力的价格。同时给你一个整数 money ，表示你一开始拥有的钱数。
 *
 * 你必须购买 恰好 两块巧克力，而且剩余的钱数必须是 非负数 。同时你想最小化购买两块巧克力的总花费。
 *
 * 请你返回在购买两块巧克力后，最多能剩下多少钱。如果购买任意两块巧克力都超过了你拥有的钱，请你返回 money 。注意剩余钱数必须是非负数
 *
 * 示例1：
 * 输入：prices = [1,2,2], money = 3
 * 输出：0
 * 解释：分别购买价格为 1 和 2 的巧克力。你剩下 3 - 3 = 0 块钱。所以我们返回 0
 *
 * 示例2：
 * 输入：prices = [3,2,3], money = 3
 * 输出：3
 * 解释：购买任意 2 块巧克力都会超过你拥有的钱数，所以我们返回 3 。
 *
 * 提示：
 * 2 <= prices.length <= 50
 * 1 <= prices[i] <= 100
 * 1 <= money <= 100
 *
 * @author Garden
 * @date: 2023/9/14 14:37
 */
public class Solution271 {

    public int buyChoco(int[] prices, int money) {
        int fmin = -2, smin = -1, n = prices.length;
        if (prices[0] < prices[1]) {
           fmin = prices[0];
           smin = prices[1];
        } else {
            fmin = prices[1];
            smin = prices[0];
        }
        for (int i = 2; i < n; i++) {
            if (prices[i] <= fmin) {
                int t = fmin;
                fmin = prices[i];
                smin = t;
            } else if (prices[i] >= fmin && prices[i] < smin) {
                smin = prices[i];
            }
        }
        int ans = money - (fmin + smin);
        return ans < 0 ? money : ans;
    }

    public static void main(String[] args) {
        Solution271 solution271 = new Solution271();
        System.out.println(solution271.buyChoco(new int[]{41,1,28,2,92,97,1,87}, 68));
    }

}
