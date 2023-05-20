package 两句话中的不常见单词;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 *
 * 句子 是一串由空格分隔的单词。每个 单词 仅由小写字母组成。
 *
 * 如果某个单词在其中一个句子中恰好出现一次，在另一个句子中却 没有出现 ，那么这个单词就是 不常见的 。
 *
 * 给你两个 句子 s1 和 s2 ，返回所有 不常用单词 的列表。返回列表中单词可以按 任意顺序 组织。
 *
 * 示例1：
 * 输入：s1 = "this apple is sweet", s2 = "this apple is sour"
 * 输出：["sweet","sour"]
 *
 * 示例2：
 * 输入：s1 = "apple apple", s2 = "banana"
 * 输出：["banana"]
 *
 * 提示：
 * 1 <= s1.length, s2.length <= 200
 * s1 和 s2 由小写英文字母和空格组成
 * s1 和 s2 都不含前导或尾随空格
 * s1 和 s2 中的所有单词间均由单个空格分隔
 *
 * @author Garden
 * @date: 2023/5/20 13:55
 */
public class Solution171 {

    public String[] uncommonFromSentences(String s1, String s2) {
        List<String> ans = new ArrayList<>();
        Map<String, Long> m1 = Arrays.stream(s1.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<String, Long> m2 = Arrays.stream(s2.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        for (Map.Entry<String, Long> entry : m1.entrySet()) {
            if (entry.getValue() == 1L && !m2.containsKey(entry.getKey())) {
                ans.add(entry.getKey());
            }
        }
        for (Map.Entry<String, Long> entry : m2.entrySet()) {
            if (entry.getValue() == 1L && !m1.containsKey(entry.getKey())) {
                ans.add(entry.getKey());
            }
        }
        return ans.toArray(new String[0]);
    }

    public static void main(String[] args) {
        Solution171 solution171 = new Solution171();
        System.out.println(solution171.uncommonFromSentences("s z z z s", "s z ejt"));
    }

}
