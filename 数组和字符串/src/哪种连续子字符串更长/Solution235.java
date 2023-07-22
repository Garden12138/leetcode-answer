package 哪种连续子字符串更长;

/**
 *
 * 给你一个二进制字符串 s 。如果字符串中由 1 组成的 最长 连续子字符串 严格长于 由 0 组成的 最长 连续子字符串，返回 true ；否则，返回 false 。
 *
 *     例如，s = "110100010" 中，由 1 组成的最长连续子字符串的长度是 2 ，由 0 组成的最长连续子字符串的长度是 3 。
 *
 * 注意，如果字符串中不存在 0 ，此时认为由 0 组成的最长连续子字符串的长度是 0 。字符串中不存在 1 的情况也适用此规则
 *
 * 示例1：
 * 输入：s = "1101"
 * 输出：true
 * 解释：
 * 由 1 组成的最长连续子字符串的长度是 2："1101"
 * 由 0 组成的最长连续子字符串的长度是 1："1101"
 * 由 1 组成的子字符串更长，故返回 true 。
 *
 * 示例2：
 * 输入：s = "111000"
 * 输出：false
 * 解释：
 * 由 1 组成的最长连续子字符串的长度是 3："111000"
 * 由 0 组成的最长连续子字符串的长度是 3："111000"
 * 由 1 组成的子字符串不比由 0 组成的子字符串长，故返回 false 。
 *
 * 示例3：
 * 输入：s = "110100010"
 * 输出：false
 * 解释：
 * 由 1 组成的最长连续子字符串的长度是 2："110100010"
 * 由 0 组成的最长连续子字符串的长度是 3："110100010"
 * 由 1 组成的子字符串不比由 0 组成的子字符串长，故返回 false 。
 *
 * 提示：
 * 1 <= s.length <= 100
 * s[i] 不是 '0' 就是 '1'
 *
 * @author Garden
 * @date: 2023/7/22 14:18
 */
public class Solution235 {

    public boolean checkZeroOnes(String s) {
        int oneSum = 0, zeroSum = 0;
        int oneCurr = 0, zeroCurr = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            char c = s.charAt(i);
            if (c == '1') {
                oneCurr++;
                zeroCurr = 0;
            } else {
                zeroCurr++;
                oneCurr = 0;
            }
            oneSum = Math.max(oneSum, oneCurr);
            zeroSum = Math.max(zeroSum, zeroCurr);
        }
        return oneSum > zeroSum;
    }

}
