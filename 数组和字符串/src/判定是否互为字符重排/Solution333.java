package 判定是否互为字符重排;

/**
 *
 * 给定两个由小写字母组成的字符串 s1 和 s2，请编写一个程序，确定其中一个字符串的字符重新排列后，能否变成另一个字符串。
 *
 * 示例1：
 * 输入: s1 = "abc", s2 = "bca"
 * 输出: true
 *
 * 示例2：
 * 输入: s1 = "abc", s2 = "bad"
 * 输出: false
 *
 * 说明：
 * 0 <= len(s1) <= 100
 * 0 <= len(s2) <= 100
 *
 * @author Garden
 * @date: 2023/11/15 09:58
 */
public class Solution333 {

    public boolean CheckPermutation(String s1, String s2) {
        int[] arr = new int[26];
        for (char ch : s1.toCharArray()) {
            arr[ch - 'a']++;
        }
        for (char ch : s2.toCharArray()) {
            arr[ch - 'a']--;
        }
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                return false;
            }
        }
        return true;
    }

}
