package 最长回文子串;

/**
 * 给定一个字符串 s，找到 s 中最长的回文子串。你可以假设 s 的最大长度为 1000
 * 示例1：
 * 输入: "babad"
 * 输出: "bab"
 * 注意: "aba" 也是一个有效答案。
 * 示例2：
 * 输入: "cbbd"
 * 输出: "bb"
 * Created by Garden on 2020-08-10 21:07
 */
public class Solution8 {

    public String longestPalindrome(String s) {
        //回文串字符长度至少为2位且从左到右和从右到左字符串相同
        if (s.length() < 2) {
            return s;
        }
        //列举字符串所有子串，判断每个子串是否最长回文子串（先判断子串长度大于当前最长回文子串长度，是则判断子串是否为回文子串，是则替换当前最长回文子串标记）
        //字符串转换为字符数组操作
        char[] arr = s.toCharArray();
        //初始化最长回文子串标记：下标 + 长度
        int index = 0;
        int length = 1;
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                //子串长度大于当前最长回文子串长度且子串为回文子串，替换当前最长回文子串标记
                if (j - i + 1 > length && validPalindromic(arr,i,j)) {
                    index = i;
                    length = j - i + 1;
                }
            }
        }
        return s.substring(index,index + length);
    }

    private boolean validPalindromic(char[] charArray, int left, int right) {
        while (left < right) {
            if (charArray[left] != charArray[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        Solution8 solution8 = new Solution8();
        System.err.println(solution8.longestPalindrome("babad"));
    }

}
