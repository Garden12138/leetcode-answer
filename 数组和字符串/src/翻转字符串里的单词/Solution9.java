package 翻转字符串里的单词;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 给定一个字符串，逐个翻转字符串中的每个单词
 * 示例1：
 * 输入: "the sky is blue"
 * 输出: "blue is sky the"
 * 说明：
   无空格字符构成一个单词。
   输入字符串可以在前面或者后面包含多余的空格，但是反转后的字符不能包括。
   如果两个单词间有多余的空格，将反转后单词间的空格减少到只含一个
 * Created by Garden on 2020/8/11.
 */
public class Solution9 {

    public String reverseWords(String s) {
        //去除前后空格
        s = s.trim();
        //根据正则分割字符串获取正序字符串集合
        List<String> wordsList = Arrays.asList(s.split("\\s+"));
        //反转集合里的正序字符串
        Collections.reverse(wordsList);
        //连接集合里反序字符串
        return String.join(" ",wordsList);
    }

    public static void main(String[] args) {
        Solution9 solution9 = new Solution9();
        System.err.println(solution9.reverseWords(" the sky is  blue "));
    }

}
