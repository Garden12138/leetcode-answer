package 单词规律;

import java.util.HashMap;
import java.util.Map;

/**
 * 单词规律
 *
 * 给定一种规律 pattern 和一个字符串 s ，判断 s 是否遵循相同的规律。
 * 这里的遵循指完全匹配，例如，pattern里的每个字母和字符串s中的每个非空单词之间存在着双向连接的对应规律。
 *
 * 示例1：
 * 输入: pattern = "abba", s = "dog cat cat dog"
 * 输出: true
 *
 * 示例2：
 * 输入:pattern = "abba", s = "dog cat cat fish"
 * 输出: false
 *
 * 示例3：
 * 输入: pattern = "aaaa", s = "dog cat cat dog"
 * 输出: false
 *
 * 提示：
 * 1 <= pattern.length <= 300
 * pattern只包含小写英文字母
 * 1 <= s.length <= 3000
 * s只包含小写英文字母和' '
 * s不包含任何前导或尾随对空格
 * s中每个单词都被单个空格分隔
 *
 * @author Garden
 * @date: 2023/2/24 21:20
 */
public class Solution89 {

    public boolean wordPattern(String pattern, String s) {
        char[] patterns = pattern.toCharArray();
        String[] words = s.split(" ");
        if (patterns.length != words.length) {
            return false;
        }
        // 使用辅助哈希Map
        Map<Character, String> patternMap = new HashMap<>();
        Map<String, Character> wordMap = new HashMap<>();
        for (int i = 0; i < words.length; i++) {
            String wordIn = patternMap.putIfAbsent(patterns[i], words[i]);
            if (null == wordIn) {
                wordIn = words[i];
            }
            Character patternIn = wordMap.putIfAbsent(words[i], patterns[i]);
            if (null == patternIn) {
                patternIn = patterns[i];
            }
            if (!patternIn.equals(patterns[i]) || !wordIn.equals(words[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Solution89 solution89 = new Solution89();
        System.out.println("示例1：" + solution89.wordPattern("abba", "dog cat cat dog"));
        System.out.println("示例2：" + solution89.wordPattern("abba", "dog cat cat fish"));
        System.out.println("示例3：" + solution89.wordPattern("aaaa", "dog cat cat dog"));
    }

}
