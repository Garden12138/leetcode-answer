package 有效的字母异位词;

import java.util.Arrays;

/**
 * 有效的字母异位词
 *
 * 给定两个字符串 s 和 t ，编写一个函数来判断 t 是否是 s 的字母异位词。
 * 注意：若 s 和 t 中每个字符出现的次数都相同，则称 s 和 t 互为字母异位词。
 *
 * 示例1：
 * 输入: s = "anagram", t = "nagaram"
 * 输出: true
 *
 * 示例2：
 * 输入: s = "rat", t = "car"
 * 输出: false
 *
 * 提示：
 * 1 <= s.length, t.length <= 5 * 104
 * s 和 t 仅包含小写字母
 *
 * 进阶:如果输入字符串包含 unicode 字符怎么办？你能否调整你的解法来应对这种情况？
 *
 * @author Garden
 * @date: 2023/2/23 21:13
 */
public class Solution88 {

    public boolean isAnagram(String s, String t) {
        int sn = s.length();
        int tn = t.length();
        if (sn != tn) {
            return false;
        }
        char[] schar = s.toCharArray();
        char[] tchar = t.toCharArray();
        Arrays.sort(schar);
        Arrays.sort(tchar);
        for (int i = 0; i < sn; i++) {
            if (schar[i] != tchar[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution88 solution88 = new Solution88();
        System.out.println("示例1：" + solution88.isAnagram("anagram", "nagaram"));
        System.out.println("示例2：" + solution88.isAnagram("rat", "car"));
        System.out.println("示例3：" + solution88.isAnagram("ac", "bb"));
        System.out.println("示例4：" + solution88.isAnagram("a", "ab"));
    }

}
