package 判断句子是否为全字母句;

/**
 * 全字母句 指包含英语字母表中每个字母至少一次的句子。
 *
 * 给你一个仅由小写英文字母组成的字符串 sentence ，请你判断 sentence 是否为 全字母句 。
 *
 * 如果是，返回 true ；否则，返回 false 。
 *
 * 示例1：
 * 输入：sentence = "thequickbrownfoxjumpsoverthelazydog"
 * 输出：true
 * 解释：sentence 包含英语字母表中每个字母至少一次。
 *
 * 示例2：
 * 输入：sentence = "leetcode"
 * 输出：false
 *
 * 提示：
 * 1 <= sentence.length <= 1000
 * sentence 由小写英语字母组成
 *
 * @author Garden
 * @date: 2023/5/15 19:41
 */
public class Solution166 {

    public boolean checkIfPangram(String sentence) {
        int[] arr = new int[26];
        for (char c : sentence.toCharArray()) {
            arr[c - 'a']++;
        }
        for (int e : arr) {
            if (e == 0) {
                return false;
            }
        }
        return true;
    }

}
