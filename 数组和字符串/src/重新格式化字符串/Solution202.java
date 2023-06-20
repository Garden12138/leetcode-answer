package 重新格式化字符串;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * 给你一个混合了数字和字母的字符串 s，其中的字母均为小写英文字母。
 *
 * 请你将该字符串重新格式化，使得任意两个相邻字符的类型都不同。也就是说，字母后面应该跟着数字，而数字后面应该跟着字母。
 *
 * 请你返回 重新格式化后 的字符串；如果无法按要求重新格式化，则返回一个 空字符串 。
 *
 * 示例1：
 * 输入：s = "a0b1c2"
 * 输出："0a1b2c"
 * 解释："0a1b2c" 中任意两个相邻字符的类型都不同。 "a0b1c2", "0a1b2c", "0c2a1b" 也是满足题目要求的答案。
 *
 * 示例2：
 * 输入：s = "leetcode"
 * 输出：""
 * 解释："leetcode" 中只有字母，所以无法满足重新格式化的条件。
 *
 * 示例3：
 * 输入：s = "1229857369"
 * 输出：""
 * 解释："1229857369" 中只有数字，所以无法满足重新格式化的条件。
 *
 * 示例4：
 * 输入：s = "covid2019"
 * 输出："c2o0v1i9d"
 *
 * 示例5：
 * 输入：s = "ab123"
 * 输出："1a2b3"
 *
 * @author Garden
 * @date: 2023/6/20 20:52
 */
public class Solution202 {

    public String reformat(String s) {
        if (s.length() == 1) {
            return s;
        }
        List<Character> letters = new ArrayList<>();
        List<Character> nums = new ArrayList<>();
        for (char ch : s.toCharArray()) {
            if (Character.isLetter(ch)) {
                letters.add(ch);
            } else {
                nums.add(ch);
            }
        }
        StringBuffer ans = new StringBuffer();
        int ls = letters.size();
        int ns = nums.size();
        if (ls != 0 && ns != 0 && ls == ns) {
            for (int i = 0; i < ls; i++) {
                ans.append(letters.get(i)).append(nums.get(i));
            }
        } else if (ls != 0 && ns != 0 && ls == ns - 1) {
            for (int i = 0; i < ls; i++) {
                ans.append(nums.get(i)).append(letters.get(i));
            }
            ans.append(nums.get(ns - 1));
        } else if (ls != 0 && ns != 0 && ls - 1 == ns) {
            for (int i = 0; i < ns; i++) {
                ans.append(letters.get(i)).append(nums.get(i));
            }
            ans.append(letters.get(ls - 1));
        }
        return ans.toString();
    }

}
