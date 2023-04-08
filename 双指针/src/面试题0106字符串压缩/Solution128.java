package 面试题0106字符串压缩;

import java.util.List;

/**
 * 字符串压缩。利用字符重复出现的次数，编写一种方法，实现基本的字符串压缩功能。比如，字符串aabcccccaaa会变为a2b1c5a3。若“压缩”后的字符串没有变短，则返回原先的字符串。你可以假设字符串中只包含大小写英文字母（a至z）。
 *
 * 示例1：
 *  输入："aabcccccaaa"
 *  输出："a2b1c5a3"
 * 示例2：
 *  输入："abbccd"
 *  输出："abbccd"
 *  解释："abbccd"压缩后为"a1b2c2d1"，比原字符串长度更长。
 *
 * 提示：
 * 字符串长度在[0, 50000]范围内。
 *
 * @author Garden
 * @date: 2023/4/7 21:29
 */
public class Solution128 {

    public String compressString(String S) {
        if (S.length() == 1) {
            return S;
        }
        StringBuffer sb = new StringBuffer();
        char[] chars = S.toCharArray();
        int i = 0;
        int j = 1;
        int count = 1;
        while (i <= chars.length - 1) {
            char a = chars[i];
            if (j == chars.length) {
                sb.append(a).append(count);
                break;
            }
            char b = chars[j];
            if (a == b) {
                count++;
                j++;
            } else {
                sb.append(a).append(count);
                i = j;
                j++;
                count = 1;
            }
        }
        String res = sb.toString();
        return res.length() >= S.length() ? S : res;
    }

    public static void main(String[] args) {
        Solution128 solution128 = new Solution128();
        System.out.println("示例1：" + solution128.compressString("aabcccccaaa"));
        System.out.println("示例2：" + solution128.compressString("abbccd"));
    }

}
