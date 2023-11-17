package 两个相同字符之间的最长子字符串;

import java.util.HashMap;
import java.util.Map;

/**
 *
 * 给你一个字符串 s，请你返回 两个相同字符之间的最长子字符串的长度 ，计算长度时不含这两个字符。如果不存在这样的子字符串，返回 -1 。
 *
 * 子字符串 是字符串中的一个连续字符序列。
 *
 * 示例1：
 * 输入：s = "aa"
 * 输出：0
 * 解释：最优的子字符串是两个 'a' 之间的空子字符串。
 *
 * 示例2：
 * 输入：s = "abca"
 * 输出：2
 * 解释：最优的子字符串是 "bc"
 *
 * 示例3：
 * 输入：s = "cbzxy"
 * 输出：-1
 * 解释：s 中不存在出现出现两次的字符，所以返回 -1 。
 *
 * 示例4：
 * 输入：s = "cabbac"
 * 输出：4
 * 解释：最优的子字符串是 "abba" ，其他的非最优解包括 "bb" 和 ""
 *
 * 提示：
 * 1 <= s.length <= 300
 * s 只含小写英文字母
 *
 * @author Garden
 * @date: 2023/11/17 14:25
 */
public class Solution335 {

    public int maxLengthBetweenEqualCharacters(String s) {
        int ans = -1;
        for (int i = 0; i < s.length(); i++) {
            int n = s.lastIndexOf(s.charAt(i));
            ans = Math.max(ans, n - i - 1);
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution335 solution335 = new Solution335();
        System.out.println(solution335.maxLengthBetweenEqualCharacters("aa"));
        System.out.println(solution335.maxLengthBetweenEqualCharacters("abca"));
        System.out.println(solution335.maxLengthBetweenEqualCharacters("cbzxy"));
        System.out.println(solution335.maxLengthBetweenEqualCharacters("cabbac"));
    }

}
