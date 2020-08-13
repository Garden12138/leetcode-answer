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
public class Solution9 {

    public int strStr(String haystack, String needle) {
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
            System.err.println(sub);
            if (1 == sub.length()) {
                next[nextInedx++] = 0;
                continue;
            }
            int maxLength = 0;
            for(int i = 0,j = sub.length() - 1; i < j; i++,j--) {
                System.err.println("前缀：" + sub.substring(0,i + 1));
                System.err.println("后缀：" + sub.substring(j,sub.length()));
                if (sub.substring(0,i + 1).equals(sub.substring(j,sub.length())) && sub.substring(0,i + 1).length() > maxLength) {
                    maxLength = sub.substring(0,i + 1).length();
                }
            }
            next[nextInedx++] = maxLength;
        }
        //开始匹配，匹配成功=>模式串下标大于最后一位元素下标 匹配失败=>主串下标大于最后一位元素下标
        int i = 0,j = 0;
        boolean success = false;
        while (i < haystack.length() && j < needle.length()) {

        }

        return -1;
    }

    public static void main(String[] args) {
        Solution9 solution9 = new Solution9();
        System.err.println(solution9.strStr("hello","ACTGPACY"));
    }

}
