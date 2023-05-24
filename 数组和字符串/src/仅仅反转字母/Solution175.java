package 仅仅反转字母;

/**
 * 给你一个字符串 s ，根据下述规则反转字符串：
 *
 *     所有非英文字母保留在原有位置。
 *     所有英文字母（小写或大写）位置反转。
 *
 * 返回反转后的 s 。
 *
 * 示例1：
 * 输入：s = "ab-cd"
 * 输出："dc-ba"
 *
 * 示例2：
 * 输入：s = "a-bC-dEf-ghIj"
 * 输出："j-Ih-gfE-dCba"
 *
 * 示例3：
 * 输入：s = "Test1ng-Leet=code-Q!"
 * 输出："Qedo1ct-eeLg=ntse-T!"
 *
 * @author Garden
 * @date: 2023/5/24 19:50
 */
public class Solution175 {

    public String reverseOnlyLetters(String s) {
        char[] chars = s.toCharArray();
        int i = 0, j = s.length() - 1;
        while (i < j) {
            if (Character.isLetter(chars[i]) && Character.isLetter(chars[j])) {
                char tmp = chars[i];
                chars[i] = chars[j];
                chars[j] = tmp;
                i++;
                j--;
            }
            if (!Character.isLetter(chars[i])) {
                i++;
            }
            if (!Character.isLetter(chars[j])) {
                j--;
            }
        }
        return new String(chars);
    }

}
