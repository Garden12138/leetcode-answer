package 交替数字和;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * 给你一个正整数 n 。n 中的每一位数字都会按下述规则分配一个符号：
 *
 *     最高有效位 上的数字分配到 正 号。
 *     剩余每位上数字的符号都与其相邻数字相反。
 *
 * 返回所有数字及其对应符号的和。
 *
 * 示例1：
 * 输入：n = 521
 * 输出：4
 * 解释：(+5) + (-2) + (+1) = 4
 *
 * 示例2：
 * 输入：n = 111
 * 输出：1
 * 解释：(+1) + (-1) + (+1) = 1
 *
 * 示例3：
 * 输入：n = 886996
 * 输出：0
 * 解释：(+8) + (-8) + (+6) + (-9) + (+9) + (-6) = 0
 *
 * 提示：
 * 1 <= n <= 109
 *
 * @author Garden
 * @date: 2023/7/12 20:00
 */
public class Solution225 {

    public int alternateDigitSum(int n) {
        List<Integer> list = new ArrayList<>();
        while (n != 0) {
            list.add(n % 10);
            n /= 10;
        }
        int ans = 0;
        boolean z = true;
        for (int i = list.size() - 1; i >= 0 ; i--) {
            if (z) {
                ans += list.get(i);
                z = false;
            } else {
                ans -= list.get(i);
                z = true;
            }
        }
        return ans;
    }

}
