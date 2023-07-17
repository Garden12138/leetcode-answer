package 二进制求和;

/**
 * 给你两个二进制字符串 a 和 b ，以二进制字符串的形式返回它们的和。
 *
 * 示例1：
 * 输入:a = "11", b = "1"
 * 输出："100"
 *
 * 示例2：
 * 输入：a = "1010", b = "1011"
 * 输出："10101"
 *
 * 提示：
 * 1 <= a.length, b.length <= 104
 * a 和 b 仅由字符 '0' 或 '1' 组成
 * 字符串如果不是 "0" ，就不含前导零
 *
 */
public class Solution230 {

    public String addBinary(String a, String b) {
        StringBuffer sb = new StringBuffer();
        int ai = a.length() - 1, bi = b.length() - 1, addNum = 0;
        while (ai >= 0 || bi >= 0 || addNum != 0) {
            int ae = ai >= 0 ? a.charAt(ai) - '0' : 0;
            int be = bi >= 0 ? b.charAt(bi) - '0' : 0;
            int sum = ae + be + addNum;
            if (sum < 2) {
                sb.append(sum);
                addNum = 0;
            } else {
                sb.append(sum - 2);
                addNum = 1;
            }
            ai--;
            bi--;
        }
        return sb.reverse().toString();
    }

}
