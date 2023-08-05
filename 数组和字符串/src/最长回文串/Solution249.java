package 最长回文串;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * 给定一个包含大写字母和小写字母的字符串 s ，返回 通过这些字母构造成的 最长的回文串 。
 *
 * 在构造过程中，请注意 区分大小写 。比如 "Aa" 不能当做一个回文字符串。
 *
 * 示例1：
 * 输入:s = "abccccdd"
 * 输出:7
 * 解释:
 * 我们可以构造的最长的回文串是"dccaccd", 它的长度是 7。
 *
 * 示例2：
 * 输入:s = "a"
 * 输出:1
 *
 * 示例3：
 * 输入:s = "aaaaaccc"
 * 输出:7
 *
 * 提示：
 * 1 <= s.length <= 2000
 * s 只由小写 和/或 大写英文字母组成
 *
 * @author Garden
 * @date: 2023/8/5 14:25
 */
public class Solution249 {

    public int longestPalindrome(String s) {
        int ans = 0;
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        boolean f = false;
        for (int n : map.values()) {
            if (n % 2 == 0) {
                ans += n;
            } else {
                ans += (n - 1);
                f = true;
            }
        }
        return f ? ans + 1 : ans;
    }

}
