package 统计出现过一次的公共字符串;


import java.util.HashMap;
import java.util.Map;

/**
 *
 * 给你两个字符串数组 words1 和 words2 ，请你返回在两个字符串数组中 都恰好出现一次 的字符串的数目。
 *
 * 示例1：
 * 输入：words1 = ["leetcode","is","amazing","as","is"], words2 = ["amazing","leetcode","is"]
 * 输出：2
 * 解释：
 * - "leetcode" 在两个数组中都恰好出现一次，计入答案。
 * - "amazing" 在两个数组中都恰好出现一次，计入答案。
 * - "is" 在两个数组中都出现过，但在 words1 中出现了 2 次，不计入答案。
 * - "as" 在 words1 中出现了一次，但是在 words2 中没有出现过，不计入答案。
 * 所以，有 2 个字符串在两个数组中都恰好出现了一次。
 *
 * 示例2：
 * 输入：words1 = ["b","bb","bbb"], words2 = ["a","aa","aaa"]
 * 输出：0
 * 解释：没有字符串在两个数组中都恰好出现一次。
 *
 * 示例3：
 * 输入：words1 = ["a","ab"], words2 = ["a","a","a","ab"]
 * 输出：1
 * 解释：唯一在两个数组中都出现一次的字符串是 "ab" 。
 *
 * 提示：
 * 1 <= words1.length, words2.length <= 1000
 * 1 <= words1[i].length, words2[j].length <= 30
 * words1[i] 和 words2[j] 都只包含小写英文字母
 *
 * @author Garden
 * @date: 2023/9/20 15:01
 */
public class Solution277 {

    public int countWords(String[] words1, String[] words2) {
        int ans = 0;
        Map<String, Integer> map1 = new HashMap<>();
        for (String w : words1) {
            map1.put(w, map1.getOrDefault(w, 0) + 1);
        }
        Map<String, Integer> map2 = new HashMap<>();
        for (String w : words2) {
            map2.put(w, map2.getOrDefault(w, 0) + 1);
        }
        for (Map.Entry<String, Integer> e : map1.entrySet()) {
            if (e.getValue() == 1) {
                if (map2.containsKey(e.getKey()) && map2.get(e.getKey()) == 1) {
                    ans++;
                }
            }
        }
        return ans;
    }

}
