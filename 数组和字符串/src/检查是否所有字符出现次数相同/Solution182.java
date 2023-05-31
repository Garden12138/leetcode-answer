package 检查是否所有字符出现次数相同;

/**
 *
 * 给你一个字符串 s ，如果 s 是一个 好 字符串，请你返回 true ，否则请返回 false 。
 *
 * 如果 s 中出现过的 所有 字符的出现次数 相同 ，那么我们称字符串 s 是 好 字符串。
 *
 * 示例1：
 * 输入：s = "abacbc"
 * 输出：true
 * 解释：s 中出现过的字符为 'a'，'b' 和 'c' 。s 中所有字符均出现 2 次。
 *
 * 示例2：
 * 输入：s = "aaabb"
 * 输出：false
 * 解释：s 中出现过的字符为 'a' 和 'b' 。
 * 'a' 出现了 3 次，'b' 出现了 2 次，两者出现次数不同。
 *
 * 提示：
 * 1 <= s.length <= 1000
 * s 只包含小写英文字母
 *
 * @author Garden
 * @date: 2023/5/31 19:39
 */
public class Solution182 {

    public boolean areOccurrencesEqual(String s) {
        int[] arr = new int[26];
        for (char c : s.toCharArray()) {
            arr[c - 'a']++;
        }
        int index = 0;
        while (index < arr.length) {
            if (arr[index] != 0) {
                break;
            }
            index++;
        }
        if (index == arr.length - 1) {
            return true;
        }
        int count = arr[index];
        for (int i = index + 1; i < arr.length; i++) {
            int curr = arr[i];
            if (curr != 0 && curr != count) {
                return false;
            }
        }
        return true;
    }

}
