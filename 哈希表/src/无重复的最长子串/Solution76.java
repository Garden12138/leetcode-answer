package 无重复的最长子串;

import java.util.HashSet;
import java.util.Set;

/**
 * 给定一个字符串，请你找出其中不含有重复字符的 最长子串 的长度。
 *
 * 示例1：
 * 输入: s = "abcabcbb"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "abc"，所以其长度为 3。
 *
 * 示例2：
 * 输入: s = "bbbbb"
 * 输出: 1
 * 解释: 因为无重复字符的最长子串是 "b"，所以其长度为 1。
 *
 * 示例3：
 * 输入: s = "pwwkew"
 * 输出: 3
 * 解释: 因为无重复字符的最长子串是 "wke"，所以其长度为 3。
 *      请注意，你的答案必须是 子串 的长度，"pwke" 是一个子序列，不是子串。
 *
 * 示例4：
 * 输入: s = ""
 * 输出: 0
 *
 * 提示：
 * 0 <= s.length <= 5 * 104
 * s 由英文字母、数字、符号和空格组成
 *
 * Created by Garden on 2020-12-01 09:58
 */
public class Solution76 {

    public int lengthOfLongestSubstring(String s) {
        //使用哈希集合辅助实现
        Set<Character> set = new HashSet<>();
        //声明不重复子串最长长度
        int maxLength = 0;
        //使用双指针滑动窗口
        //初始化窗口结束边
        int end = -1;
        for (int start = 0; start < s.length(); start++) {
            //窗口开始边向右移动一格
            if (0 != start) {
                set.remove(s.charAt(start - 1));
            }
            //窗口结束边一直向右移动，直至结束或找到不重复子串
            while (end + 1 < s.length() && !set.contains(s.charAt(end + 1))) {
                set.add(s.charAt(end + 1));
                end++;
            }
            //取不重复子串长度最大值
            maxLength = Math.max(maxLength,end - start + 1);
        }
        return maxLength;
    }

}
