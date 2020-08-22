package 反转字符串中的单词III;

import java.util.Arrays;

/**
 * 给定一个字符串，你需要反转字符串中每个单词的字符顺序，同时仍保留空格和单词的初始顺序。
 *
 * 示例：
 * 输入："Let's take LeetCode contest"
 * 输出："s'teL ekat edoCteeL tsetnoc"
 *
 * Created by Garden on 2020/8/22.
 */
public class Solution19 {

    public String reverseWords(String s) {
        //使用快慢指针循环遍历，快指针每次移动一位，
        //当字符为空格时，在慢指针与快指针区间的字符串进行反转操作，记录当前快指针位置为慢指针位置
        char[] chars = s.toCharArray();
        int fastpoint = 0,slowpoint = 0,fastpointtmp;
        char tmp;
        while (fastpoint < chars.length) {
            if (chars[fastpoint] == ' ' || fastpoint == chars.length - 1) {
                fastpointtmp = fastpoint == chars.length - 1 ? fastpoint : fastpoint - 1;
                while (slowpoint < fastpointtmp) {
                    tmp = chars[slowpoint];
                    chars[slowpoint] = chars[fastpointtmp];
                    chars[fastpointtmp] = tmp;
                    slowpoint++;
                    fastpointtmp--;
                }
                slowpoint = fastpoint + 1;
            }
            fastpoint++;
        }
        return String.valueOf(chars);
    }

    public static void main(String[] args) {
        Solution19 solution19 = new Solution19();
        System.err.println(solution19.reverseWords("Let's take LeetCode contest"));
    }
}
