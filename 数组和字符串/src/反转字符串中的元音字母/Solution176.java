package 反转字符串中的元音字母;

/**
 *
 * 给你一个字符串 s ，仅反转字符串中的所有元音字母，并返回结果字符串。
 *
 * 元音字母包括 'a'、'e'、'i'、'o'、'u'，且可能以大小写两种形式出现不止一次。
 *
 * 示例1：
 * 输入：s = "hello"
 * 输出："holle"
 *
 * 示例2：
 * 输入：s = "leetcode"
 * 输出："leotcede"
 *
 * 提示：
 * 1 <= s.length <= 3 * 105
 * s 由 可打印的 ASCII 字符组成
 *
 * @author Garden
 * @date: 2023/5/25 19:56
 */
public class Solution176 {

    public String reverseVowels(String s) {
        char[] ans = s.toCharArray();
        int i = 0, j = ans.length - 1;
        while (i < j) {
            if (isVowel(ans[i]) && isVowel(ans[j])) {
                if (ans[i] != ans[j]) {
                    char t = ans[i];
                    ans[i] = ans[j];
                    ans[j] = t;
                }
                i++;
                j--;
                continue;
            }
            if (!isVowel(ans[i])) {
                i++;
            }
            if (!isVowel(ans[j])) {
                j--;
            }
        }
        return new String(ans);
    }

    private boolean isVowel(char c) {
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'
                || c == 'A' || c == 'E' || c == 'I' || c == 'O' || c == 'U';
    }

}
