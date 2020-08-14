package 实现strStr;

/**
 * 实现 strStr() 函数。
 * 给定一个 haystack 字符串和一个 needle 字符串，在 haystack 字符串中找出 needle 字符串出现的第一个位置 (从0开始)。
 * 如果不存在，则返回  -1
 *
 * 示例1：
 * 输入: haystack = "hello", needle = "ll"
 * 输出: 2
 *
 * 示例2：
 * 输入: haystack = "aaaaa", needle = "bba"
 * 输出: -1
 * Created by Garden on 2020-08-13 21:08
 */
public class Solution10 {

    public int strStr(String haystack, String needle) {
        if ("".equals(needle))  {
            return 0;
        }
        if (("".equals(haystack) && !"".equals(needle))){
            return -1;
        }
        //使用KMP算法匹配字符串
        //构建模式串（needle）Next数组，记录模式串每个字符匹配失败时重新开始匹配的位置
        //声明Next数组
        int[] next = new int[needle.length()];
        //计算最长公共前缀后缀的长度作为重新开始匹配的位置，第一位元素前面没有其他元素，令next[0] = -1;
        next[0] = -1;
        //罗列除本身外的所有前缀子串，计算每个子串中前缀与后缀相同的最长长度
        int nextInedx = 1;
        StringBuffer subBuff = new StringBuffer();
        while (nextInedx < needle.length()) {
            String sub = subBuff.append(needle.charAt(nextInedx - 1)).toString();
            System.err.println("前缀子串：" + sub);
            if (1 == sub.length()) {
                next[nextInedx++] = 0;
                continue;
            }
            int maxLength = 0;
            for(int i = 0,j = sub.length() - 1; i < sub.length() - 1 && j > 0; i++,j--) {
                if (sub.substring(0,i + 1).equals(sub.substring(j,sub.length())) && sub.substring(0,i + 1).length() > maxLength) {
                    System.err.println("公共前缀：" + sub.substring(0,i + 1));
                    System.err.println("公共后缀：" + sub.substring(j,sub.length()));
                    System.err.println("长度：" + sub.substring(0,i + 1).length());
                    System.err.println("最长长度：" + maxLength);
                    System.err.println("i：" + i);
                    System.err.println("j：" + j);
                    System.err.println(">>>>>>>>>>>");
                    maxLength = sub.substring(0,i + 1).length();
                }
            }
            next[nextInedx++] = maxLength;
        }

        //输出next数组
        for (int i = 0; i < next.length; i++) {
            System.err.print(next[i] + " ");
        }
        System.err.println();

        //开始匹配，
        // 如果某个字符不匹配，则重置模式串中该字符的位置（若重置位置为-1时，则主串匹配位置往后移一位），
        // 如果j == needle.length() - 1 且needle(j) == haystack(i)，则匹配成功，返回主串下标为 i - needle.length() + 1
        int i = 0,j = 0;
        while (i < haystack.length() && j < needle.length()) {
            if (haystack.charAt(i) != needle.charAt(j)){
                int resetIndex = next[j];
                if (resetIndex == -1) {
                    i++;
                    j = 0;
                }else {
                    j = resetIndex;
                }
            }else {
                if (j == needle.length() - 1) {
                    return i - needle.length() + 1;
                }
                i++;
                j++;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Solution10 solution10 = new Solution10();
        System.err.println(solution10.strStr("abbabaaaabbbaabaabaabbbaaabaaaaaabbbabbaabbabaabbabaaaaababbabbaaaaabbbbaaabbaaabbbbabbbbaaabbaaaaababbaababbabaaabaabbbbbbbaabaabaabbbbababbbababbaaababbbabaabbaaabbbbaabbabaaaabbbaabaabaabbbaaabaaaaaabbbabbaabbabaabbabaaaaababbabbaaaaabbbbaaabbaaabbbbabbbbaaabbaaaaababbaababbabaaabaabbbbbbbaabaabaabbbbababbbababbaaababbbabaabbaaabbbba","bbbbbbaa"));
    }

}
