package 字符的最短距离;

/**
 * 给你一个字符串 s 和一个字符 c ，且 c 是 s 中出现过的字符。
 * 返回一个整数数组 answer ，其中 answer.length == s.length 且 answer[i] 是 s 中从下标 i 到离它 最近 的字符 c 的 距离 。
 * 两个下标 i 和 j 之间的 距离 为 abs(i - j) ，其中 abs 是绝对值函数。
 *
 * 示例1：
 * 输入：s = "loveleetcode", c = "e"
 * 输出：[3,2,1,0,1,0,0,1,2,2,1,0]
 * 解释：字符 'e' 出现在下标 3、5、6 和 11 处（下标从 0 开始计数）。
 * 距下标 0 最近的 'e' 出现在下标 3 ，所以距离为 abs(0 - 3) = 3 。
 * 距下标 1 最近的 'e' 出现在下标 3 ，所以距离为 abs(1 - 3) = 2 。
 * 对于下标 4 ，出现在下标 3 和下标 5 处的 'e' 都离它最近，但距离是一样的 abs(4 - 3) == abs(4 - 5) = 1 。
 * 距下标 8 最近的 'e' 出现在下标 6 ，所以距离为 abs(8 - 6) = 2 。
 *
 * 示例2：
 * 输入：s = "aaab", c = "b"
 * 输出：[3,2,1,0]
 *
 * 提示：
 * 1 <= s.length <= 104
 * s[i] 和 c 均为小写英文字母
 * 题目数据保证 c 在 s 中至少出现一次
 *
 * @author Garden
 * @date: 2023/4/9 13:50
 */
public class Solution130 {

    public int[] shortestToChar(String s, char c) {
        int[] res = new int[s.length()];
        char[] chars = s.toCharArray();
        for (int i = 0; i < chars.length; i++) {
            char ch = chars[i];
            if (ch == c) {
                res[i] = 0;
            } else {
                int l = i - 1;
                int r = i + 1;
                while (l >= 0) {
                    if (chars[l] == c) {
                        break;
                    }
                    l--;
                }
                while (r <= chars.length - 1) {
                    if (chars[r] == c) {
                        break;
                    }
                    r++;
                }
                if (l >= 0 && r <= chars.length - 1) {
                    int lv = Math.abs(i - l);
                    int rv = Math.abs(i - r);
                    res[i] = lv < rv ? lv : rv;
                    continue;
                }
                if (l >= 0) {
                    res[i] = Math.abs(i - l);
                    continue;
                }
                if (r <= chars.length - 1) {
                    res[i] = Math.abs(i - r);
                }
            }
        }
        return res;
    }

}
