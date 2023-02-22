package 找不同;

/**
 * 给定两个字符串 s 和 t，它们只包含小写字母。
 * 字符串 t 由字符串 s 随机重排，然后在随机位置添加一个字母。
 * 请找出在 t 中被添加的字母。
 *
 * 示例1：
 * 输入：s = "abcd", t = "abcde"
 * 输出："e"
 * 解释：'e' 是那个被添加的字母。
 *
 * 示例2：
 * 输入：s = "", t = "y"
 * 输出："y"
 *
 * 提示：
 * 0 <= s.length <= 1000
 * t.length == s.length + 1
 * s 和 t 只包含小写字母
 *
 * @author Garden
 * @date: 2023/2/22 21:14
 */
public class Solution87 {

    public char findTheDifference(String s, String t) {
        int saSum = 0;
        int taSum = 0;
        for (int i = 0; i < s.length(); i++) {
            saSum += s.charAt(i);
        }
        for (int i = 0; i < t.length(); i++) {
            taSum += t.charAt(i);
        }
        return (char)(taSum - saSum);
    }

    public static void main(String[] args) {
        Solution87 solution87 = new Solution87();
        System.out.println("示例1：" + solution87.findTheDifference("abcd", "abcde"));
        System.out.println("示例1：" + solution87.findTheDifference("", "y"));
    }

}
