package 自定义字符串排序;

/**
 *
 * 给定两个字符串 order 和 s 。order 的所有字母都是 唯一 的，并且以前按照一些自定义的顺序排序。
 *
 * 对 s 的字符进行置换，使其与排序的 order 相匹配。更具体地说，如果在 order 中的字符 x 出现字符 y 之前，那么在排列后的字符串中， x 也应该出现在 y 之前。
 *
 * 返回 满足这个性质的 s 的任意一种排列 。
 *
 * 示例1：
 * 输入: order = "cba", s = "abcd"
 * 输出: "cbad"
 * 解释:
 * “a”、“b”、“c”是按顺序出现的，所以“a”、“b”、“c”的顺序应该是“c”、“b”、“a”。
 * 因为“d”不是按顺序出现的，所以它可以在返回的字符串中的任何位置。“dcba”、“cdba”、“cbda”也是有效的输出。
 *
 * 示例2：
 * 输入: order = "cbafg", s = "abcd"
 * 输出: "cbad"
 *
 * 提示：
 * 1 <= order.length <= 26
 * 1 <= s.length <= 200
 * order 和 s 由小写英文字母组成
 * order 中的所有字符都 不同
 *
 * @author Garden
 * @date: 2023/7/8 16:16
 */
public class Solution221 {

    public String customSortString(String order, String s) {
        StringBuffer ans = new StringBuffer();
        int[] chars = new int[26];
        for (int i = 0; i < s.length(); i++) {
            chars[s.charAt(i) - 'a']++;
        }
        for (char c : order.toCharArray()) {
            while (chars[c - 'a'] > 0) {
                ans.append(c);
                chars[c - 'a']--;
            }
        }
        for (int i = 0; i < chars.length; i++) {
            while (chars[i] > 0) {
                ans.append((char)(i + 'a'));
                chars[i]--;
            }
        }
        return ans.toString();
    }

}
