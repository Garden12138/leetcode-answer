package 面试题0101判定字符是否唯一;

/**
 *
 * 实现一个算法，确定一个字符串 s 的所有字符是否全都不同。
 *
 * 示例1：
 * 输入: s = "leetcode"
 * 输出: false
 *
 * 示例2：
 * 输入: s = "abc"
 * 输出: true
 *
 * 限制：
 * 0 <= len(s) <= 100
 * s[i]仅包含小写字母
 * 如果你不使用额外的数据结构，会很加分
 *
 * @author Garden
 * @date: 2023/11/27 10:35
 */
public class Solution345 {

    public boolean isUnique(String astr) {
        int[] arr = new int[26];
        for (char ch : astr.toCharArray()) {
            arr[ch - 'a']++;
        }
        for (int count : arr) {
            if (count > 1) {
                return false;
            }
        }
        return true;
    }

}
