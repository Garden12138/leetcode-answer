package 最后一个单词的长度;

/**
 * 给你一个字符串 s，由若干单词组成，单词前后用一些空格字符隔开。返回字符串中 最后一个 单词的长度。
 * 单词 是指仅由字母组成、不包含任何空格字符的最大子字符串。
 *
 * 示例1：
 * 输入：s = "Hello World"
 * 输出：5
 * 解释：最后一个单词是“World”，长度为5
 *
 * 示例2：
 * 输入：s = "   fly me   to   the moon  "
 * 输出：4
 * 解释：最后一个单词是“moon”，长度为4。
 *
 * 示例3：
 * 输入：s = "luffy is still joyboy"
 * 输出：6
 * 解释：最后一个单词是长度为6的“joyboy”
 *
 * @author Garden
 * @date: 2023/2/21 21:20
 */
public class Solution86 {

    public int lengthOfLastWord(String s) {
        int n = s.length();
        int length = 0;
        for (int i = n - 1; i >= 0 ; i--) {
            if (s.charAt(i) != ' ') {
                length++;
            } else {
                if (length > 0) {
                    break;
                }
            }
        }
        return length;
    }

    public static void main(String[] args) {
        Solution86 solution86 = new Solution86();
        System.out.println(solution86.lengthOfLastWord("Hello World"));
        System.out.println(solution86.lengthOfLastWord("   fly me   to   the moon  "));
        System.out.println(solution86.lengthOfLastWord("luffy is still joyboy"));
    }

}
