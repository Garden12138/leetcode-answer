package 连续字符;

/**
 * 给你一个字符串 s ，字符串的「能量」定义为：只包含一种字符的最长非空子字符串的长度。
 *
 * 请你返回字符串 s 的 能量。
 *
 * 示例1：
 * 输入：s = "leetcode"
 * 输出：2
 * 解释：子字符串 "ee" 长度为 2 ，只包含字符 'e' 。
 *
 * 示例2：
 * 输入：s = "abbcccddddeeeeedcba"
 * 输出：5
 * 解释：子字符串 "eeeee" 长度为 5 ，只包含字符 'e' 。
 *
 * 提示：
 * 1 <= s.length <= 500
 * s 只包含小写英文字母。
 *
 * @author Garden
 * @date: 2023/6/22 14:55
 */
public class Solution204 {

    public int maxPower(String s) {
        int ans = 0;
        int slow = 0, fast = 0, n = s.length();
        while (slow < n) {
            while (fast < n && s.charAt(slow) == s.charAt(fast)) {
                fast++;
            }
            ans = Math.max(ans, fast - slow);
            slow = fast;
        }
        return ans;
    }

}
