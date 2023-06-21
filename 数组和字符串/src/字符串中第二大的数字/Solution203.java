package 字符串中第二大的数字;

/**
 *
 * 给你一个混合字符串 s ，请你返回 s 中 第二大 的数字，如果不存在第二大的数字，请你返回 -1 。
 *
 * 混合字符串 由小写英文字母和数字组成。
 *
 * 示例1：
 * 输入：s = "dfa12321afd"
 * 输出：2
 * 解释：出现在 s 中的数字包括 [1, 2, 3] 。第二大的数字是 2 。
 *
 * 示例2：
 * 输入：s = "abc1111"
 * 输出：-1
 * 解释：出现在 s 中的数字只包含 [1] 。没有第二大的数字。
 *
 * 提示：
 * 1 <= s.length <= 500
 * s 只包含小写英文字母和（或）数字。
 *
 * @author Garden
 * @date: 2023/6/21 22:00
 */
public class Solution203 {

    public int secondHighest(String s) {
        int[] arr = new int[10];
        for (char ch : s.toCharArray()) {
            if (ch >= 48 && ch <= 57) {
                arr[ch - '0']++;
            }
        }
        boolean isSecond = false;
        for (int i = arr.length - 1; i >= 0 ; i--) {
            if (arr[i] > 0) {
                if (isSecond) {
                    return i;
                } else {
                    isSecond = true;
                }
            }
        }
        return -1;
    }

}
