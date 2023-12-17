package 无重复字符串的排列组;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * 无重复字符串的排列组合。编写一种方法，计算某字符串的所有排列组合，字符串每个字符均不相同。
 *
 * 示例1：
 * 输入：S = "qwe"
 * 输出：["qwe", "qew", "wqe", "weq", "ewq", "eqw"]
 *
 * 示例2：
 * 输入：S = "ab"
 * 输出：["ab", "ba"]
 *
 * 提示：
 * 字符都是英文字母。
 * 字符串长度在[1, 9]之间。
 *
 * @author Garden
 * @date: 2023/12/17 15:27
 */
public class Solution365 {

    private List<String> ans;

    public String[] permutation(String S) {
        int n = S.length();
        StringBuilder sb = new StringBuilder();
        int[] v = new int[n];
        ans = new ArrayList<>();

        dfs(S, sb, v);

        return ans.toArray(new String[n]);
    }

    private void dfs(String s, StringBuilder sb, int[] v) {
        if (sb.length() == s.length()) {
            ans.add(new String(sb.toString()));
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            // 剪枝
            if (v[i] == 1) {
                continue;
            }
            // 做选择
            v[i] = 1;
            sb.append(s.charAt(i));
            dfs(s, sb, v);
            // 撤销选择
            v[i] = 0;
            sb.deleteCharAt(sb.length() - 1);
        }
    }

}
