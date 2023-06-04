package 删除字符使频率相同;

import java.util.Arrays;

/**
 *
 * 给你一个下标从 0 开始的字符串 word ，字符串只包含小写英文字母。你需要选择 一个 下标并 删除 下标处的字符，使得 word 中剩余每个字母出现 频率 相同。
 *
 * 如果删除一个字母后，word 中剩余所有字母的出现频率都相同，那么返回 true ，否则返回 false
 *
 * 注意：
 * 字母 x 的 频率 是这个字母在字符串中出现的次数。
 * 你 必须 恰好删除一个字母，不能一个字母都不删除。
 *
 * 示例1：
 * 输入：word = "abcc"
 * 输出：true
 * 解释：选择下标 3 并删除该字母，word 变成 "abc" 且每个字母出现频率都为 1 。
 *
 * 示例2：
 * 输入：word = "aazz"
 * 输出：false
 * 解释：我们必须删除一个字母，所以要么 "a" 的频率变为 1 且 "z" 的频率为 2 ，要么两个字母频率反过来。所以不可能让剩余所有字母出现频率相同。
 *
 * 提示：
 * 2 <= word.length <= 100
 * word 只包含小写英文字母。
 *
 * @author Garden
 * @date: 2023/6/4 15:14
 */
public class Solution186 {

    public boolean equalFrequency(String word) {
        int[] arr = new int[26];
        for (int i = 0; i < word.length(); i++) {
            arr[word.charAt(i) - 'a']++;
        }
        Arrays.sort(arr);
        if (arr[arr.length - 1] == 1) {
            return true;
        }
        int beginIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                beginIndex = i;
                break;
            }
        }
        if (beginIndex == arr.length - 1) {
            return true;
        }
        int first = arr[beginIndex], second = arr[beginIndex + 1];
        if (first == 1) {
            if (second == 1) {
                for (int i = beginIndex + 2; i < arr.length - 1; i++) {
                    if (arr[i] != second) {
                        return false;
                    }
                }
                return arr[arr.length -1] == 2;
            } else {
                for (int i = beginIndex + 2; i < arr.length; i++) {
                    if (arr[i] != second) {
                        return false;
                    }
                }
                return true;
            }
        } else  {
            for (int i = beginIndex; i < arr.length - 1; i++) {
                if (arr[i] + 1 != arr[arr.length - 1]) {
                    return false;
                }
            }
        }
        return true;
    }

}
