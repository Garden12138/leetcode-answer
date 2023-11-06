package 最大单词长度乘积;


/**
 * 给你一个字符串数组 words ，找出并返回 length(words[i]) * length(words[j]) 的最大值，并且这两个单词不含有公共字母。如果不存在这样的两个单词，返回 0 。
 * <p>
 * 示例1：
 * 输入：words = ["abcw","baz","foo","bar","xtfn","abcdef"]
 * 输出：16
 * 解释：这两个单词为 "abcw", "xtfn"。
 * <p>
 * 示例2：
 * 输入：words = ["a","ab","abc","d","cd","bcd","abcd"]
 * 输出：4
 * 解释：这两个单词为 "ab", "cd"。
 * <p>
 * 示例3：
 * 输入：words = ["a","aa","aaa","aaaa"]
 * 输出：0
 * 解释：不存在这样的两个单词。
 * <p>
 * 提示：
 * 2 <= words.length <= 1000
 * 1 <= words[i].length <= 1000
 * words[i] 仅包含小写字母
 *
 * @author Garden
 * @date: 2023/11/6 11:37
 */
public class Solution324 {

    public int maxProduct(String[] words) {
        int ans = 0, n = words.length;
        int[] wordBinary = new int[n];
        for (int i = 0; i < n; i++) {
            for (char ch : words[i].toCharArray()) {
                wordBinary[i] |= 1 << (ch - 'a');
            }
            for (int j = 0; j < i; j++) {
                if ((wordBinary[j] & wordBinary[i]) == 0) {
                    ans = Math.max(ans, words[j].length() * words[i].length());
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution324 solution324 = new Solution324();
        System.out.println(solution324.maxProduct(new String[]{"abcw", "baz", "foo", "bar", "xtfn", "abcdef"}));
        System.out.println(solution324.maxProduct(new String[]{"a", "ab", "abc", "d", "cd", "bcd", "abcd"}));
    }

}
