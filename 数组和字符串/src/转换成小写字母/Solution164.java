package 转换成小写字母;

/**
 *
 * 给你一个字符串 s ，将该字符串中的大写字母转换成相同的小写字母，返回新的字符串。
 *
 * 示例1：
 * 输入：s = "Hello"
 * 输出："hello"
 *
 * 示例2：
 * 输入：s = "here"
 * 输出："here"
 *
 * 示例3：
 * 输入：s = "LOVELY"
 * 输出："lovely"
 *
 * 提示：
 * 1 <= s.length <= 100
 * s 由 ASCII 字符集中的可打印字符组成
 *
 * @author Garden
 * @date: 2023/5/13 16:52
 */
public class Solution164 {

    public String toLowerCase(String s) {
        StringBuffer ans = new StringBuffer();
        for (char c : s.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                ans.append((char)(c + 32));
            } else {
                ans.append(c);
            }
        }
        return ans.toString();
    }

}
