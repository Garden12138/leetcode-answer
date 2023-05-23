package 剑指Offer05替换空格;

/**
 *
 * 请实现一个函数，把字符串 s 中的每个空格替换成"%20"。
 *
 * 示例1：
 * 输入：s = "We are happy."
 * 输出："We%20are%20happy."
 *
 * @author Garden
 * @date: 2023/5/23 19:35
 */
public class Solution174 {

    public String replaceSpace(String s) {
        StringBuffer ans = new StringBuffer();
        for (char c : s.toCharArray()) {
            if (c == ' ') {
                ans.append("%20");
            } else {
                ans.append(c);
            }
        }
        return ans.toString();
    }

}
