package 数组中第K个独一无二的字符串;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * 独一无二的字符串 指的是在一个数组中只出现过 一次 的字符串。
 *
 * 给你一个字符串数组 arr 和一个整数 k ，请你返回 arr 中第 k 个 独一无二的字符串 。如果 少于 k 个独一无二的字符串，那么返回 空字符串 "" 。
 *
 * 注意，按照字符串在原数组中的 顺序 找到第 k 个独一无二字符串。
 *
 * 示例1：
 * 输入：arr = ["d","b","c","b","c","a"], k = 2
 * 输出："a"
 * 解释：
 * arr 中独一无二字符串包括 "d" 和 "a" 。
 * "d" 首先出现，所以它是第 1 个独一无二字符串。
 * "a" 第二个出现，所以它是 2 个独一无二字符串。
 * 由于 k == 2 ，返回 "a" 。
 *
 * 示例2：
 * 输入：arr = ["aaa","aa","a"], k = 1
 * 输出："aaa"
 * 解释：
 * arr 中所有字符串都是独一无二的，所以返回第 1 个字符串 "aaa" 。
 *
 * 示例3：
 * 输入：arr = ["a","b","a"], k = 3
 * 输出：""
 * 解释：
 * 唯一一个独一无二字符串是 "b" 。由于少于 3 个独一无二字符串，我们返回空字符串 "" 。
 *
 * @author Garden
 * @date: 2023/11/24 09:39
 */
public class Solution342 {

    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String e : arr) {
            map.put(e, map.getOrDefault(e, 0) + 1);
        }
        List<String> list = new ArrayList<>();
        for (String e : arr) {
            if (map.get(e) == 1) {
                list.add(e);
            }
        }
        return k > list.size() ? "" : list.get(k - 1);
    }

    public static void main(String[] args) {
        Solution342 solution342 = new Solution342();
        System.out.println(solution342.kthDistinct(new String[]{"d","b","c","b","c","a"}, 2));
    }

}
