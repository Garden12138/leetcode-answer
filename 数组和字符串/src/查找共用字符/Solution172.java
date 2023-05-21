package 查找共用字符;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 给你一个字符串数组 words ，请你找出所有在 words 的每个字符串中都出现的共用字符（ 包括重复字符），并以数组形式返回。你可以按 任意顺序 返回答案。
 *
 * 示例1：
 * 输入：words = ["bella","label","roller"]
 * 输出：["e","l","l"]
 *
 * 示例2：
 * 输入：words = ["cool","lock","cook"]
 * 输出：["c","o"]
 *
 * 提示：
 * 1 <= words.length <= 100
 * 1 <= words[i].length <= 100
 * words[i] 由小写英文字母组成
 *
 * @author Garden
 * @date: 2023/5/21 11:26
 */
public class Solution172 {

    public List<String> commonChars(String[] words) {
        List<String> ans = new ArrayList<>();
        int[][] arr = new int[words.length][26];
        for (int i = 0; i < arr.length; i++) {
            String word = words[i];
            for (char c : word.toCharArray()) {
                arr[i][c - 'a'] += 1;
            }
        }
        for (int i = 0; i < 26; i++) {
            boolean flag = true;
            int min = Integer.MAX_VALUE;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j][i] == 0) {
                    flag = false;
                    break;
                }
                // 取最小值
                min = Math.min(min, arr[j][i]);
            }
            if (flag) {
                for (int k = 0; k < min; k++) {
                    ans.add(String.valueOf((char) ('a' + i)));
                }
            }
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution172 solution172 = new Solution172();
        System.out.println(solution172.commonChars(new String[]{"cool","lock","cook"}));
//        System.out.println(solution172.commonChars(new String[]{"bella","label","roller"}));
    }

}
