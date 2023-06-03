package 检测大写字母;

/**
 *
 * 我们定义，在以下情况时，单词的大写用法是正确的：
 *
 *     全部字母都是大写，比如 "USA" 。
 *     单词中所有字母都不是大写，比如 "leetcode" 。
 *     如果单词不只含有一个字母，只有首字母大写， 比如 "Google" 。
 *
 * 给你一个字符串 word 。如果大写用法正确，返回 true ；否则，返回 false 。
 *
 * 示例1：
 * 输入：word = "USA"
 * 输出：true
 *
 * 示例2：
 * 输入：word = "FlaG"
 * 输出：false
 *
 * 提示：
 * 1 <= word.length <= 100
 * word 由小写和大写英文字母组成
 *
 * @author Garden
 * @date: 2023/6/3 16:20
 */
public class Solution185 {

    public boolean detectCapitalUse(String word) {
        int n = word.length();
        if (n == 1) {
            return true;
        }
        char first = word.charAt(0);
        if (isUpCase(first)) {
            char second = word.charAt(1);
            if (isUpCase(second)) {
                for (int i = 2; i < n; i++) {
                    if (!isUpCase(word.charAt(i))) {
                        return false;
                    }
                }
                return true;
            } else {
                for (int i = 2; i < n; i++) {
                    if (isUpCase(word.charAt(i))) {
                        return false;
                    }
                }
                return true;
            }
        } else {
            for (int i = 1; i < n; i++) {
                if (isUpCase(word.charAt(i))) {
                    return false;
                }
            }
            return true;
        }
    }

    private boolean isUpCase(char c) {
        return c >= 65 && c <= 90;
    }

    public static void main(String[] args) {
        Solution185 solution185 = new Solution185();
        System.out.println(solution185.detectCapitalUse("Leetcode"));
    }

}
