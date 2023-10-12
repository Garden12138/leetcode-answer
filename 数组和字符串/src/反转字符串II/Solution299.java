package 反转字符串II;

/**
 *
 * 给定一个字符串 s 和一个整数 k，从字符串开头算起，每计数至 2k 个字符，就反转这 2k 字符中的前 k 个字符。
 *
 * 如果剩余字符少于 k 个，则将剩余字符全部反转。
 * 如果剩余字符小于 2k 但大于或等于 k 个，则反转前 k 个字符，其余字符保持原样
 *
 * 示例1：
 * 输入：s = "abcdefg", k = 2
 * 输出："bacdfeg"
 *
 * 示例2：
 * 输入：s = "abcd", k = 2
 * 输出："bacd"
 *
 * 提示：
 * 1 <= s.length <= 104
 * s 仅由小写英文组成
 * 1 <= k <= 104
 *
 * @author Garden
 * @date: 2023/10/12 10:16
 */
public class Solution299 {

    public String reverseStr(String s, int k) {
        if (k == 1) {
            return s;
        }
        StringBuffer ans = new StringBuffer();
        int n = s.length();
        int tkCount = n / (2 * k);
        int index = 1;
        while (index <= tkCount) {
            StringBuffer sb = new StringBuffer();
            sb.append(s.substring(0, k)).reverse().append(s.substring(k, 2 * k));
            ans.append(sb);
            s = s.substring(2 * k);
            index++;
        }
        if (s.length() < k) {
            StringBuffer sb = new StringBuffer(s);
            ans.append(sb.reverse());
        } else {
            StringBuffer sb = new StringBuffer();
            sb.append(s.substring(0, k)).reverse().append(s.substring(k));
            ans.append(sb);
        }
        return ans.toString();
    }

    public static void main(String[] args) {
        Solution299 solution299 = new Solution299();
        System.out.println(solution299.reverseStr("abcdefg", 2));
        System.out.println(solution299.reverseStr("abcd", 2));
    }

}
