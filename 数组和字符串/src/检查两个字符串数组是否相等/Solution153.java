package 检查两个字符串数组是否相等;

/**
 * 给你两个字符串数组 word1 和 word2 。如果两个数组表示的字符串相同，返回 true ；否则，返回 false 。
 *
 * 数组表示的字符串 是由数组中的所有元素 按顺序 连接形成的字符串。
 *
 * 示例1：
 * 输入：word1 = ["ab", "c"], word2 = ["a", "bc"]
 * 输出：true
 * 解释：
 * word1 表示的字符串为 "ab" + "c" -> "abc"
 * word2 表示的字符串为 "a" + "bc" -> "abc"
 * 两个字符串相同，返回 true
 *
 * 示例2：
 * 输入：word1 = ["a", "cb"], word2 = ["ab", "c"]
 * 输出：false
 *
 * 示例3：
 * 输入：word1  = ["abc", "d", "defg"], word2 = ["abcddefg"]
 * 输出：true
 *
 * 提示：
 * 1 <= word1.length, word2.length <= 103
 * 1 <= word1[i].length, word2[i].length <= 103
 * 1 <= sum(word1[i].length), sum(word2[i].length) <= 103
 * word1[i] 和 word2[i] 由小写字母组成
 *
 * @author Garden
 * @date: 2023/5/2 19:06
 */
public class Solution153 {

    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        int wp1 = 0, wp2 = 0, cp1 = 0, cp2 = 0;
        while (wp1 < word1.length && wp2 < word2.length) {
            if (word1[wp1].charAt(cp1) != word2[wp2].charAt(cp2)) {
                return false;
            }
            cp1++;
            if (cp1 == word1[wp1].length()) {
                wp1++;
                cp1 = 0;
            }
            cp2++;
            if (cp2 == word2[wp2].length()) {
                wp2++;
                cp2 = 0;
            }
        }
        return wp1 == word1.length && wp2 == word2.length;
    }

}
