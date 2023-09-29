package 字符串转化后的各位数字之和;

/**
 *
 * 给你一个由小写字母组成的字符串 s ，以及一个整数 k 。
 *
 * 首先，用字母在字母表中的位置替换该字母，将 s 转化 为一个整数（也就是，'a' 用 1 替换，'b' 用 2 替换，... 'z' 用 26 替换）。接着，将整数 转换 为其 各位数字之和 。共重复 转换 操作 k 次 。
 *
 * 例如，如果 s = "zbax" 且 k = 2 ，那么执行下述步骤后得到的结果是整数 8 ：
 *
 * 转化："zbax" ➝ "(26)(2)(1)(24)" ➝ "262124" ➝ 262124
 * 转换 #1：262124 ➝ 2 + 6 + 2 + 1 + 2 + 4 ➝ 17
 * 转换 #2：17 ➝ 1 + 7 ➝ 8
 * 返回执行上述操作后得到的结果整数
 *
 * 示例1：
 * 输入：s = "iiii", k = 1
 * 输出：36
 * 解释：操作如下：
 * - 转化："iiii" ➝ "(9)(9)(9)(9)" ➝ "9999" ➝ 9999
 * - 转换 #1：9999 ➝ 9 + 9 + 9 + 9 ➝ 36
 * 因此，结果整数为 36 。
 *
 * 示例2：
 * 输入：s = "leetcode", k = 2
 * 输出：6
 * 解释：操作如下：
 * - 转化："leetcode" ➝ "(12)(5)(5)(20)(3)(15)(4)(5)" ➝ "12552031545" ➝ 12552031545
 * - 转换 #1：12552031545 ➝ 1 + 2 + 5 + 5 + 2 + 0 + 3 + 1 + 5 + 4 + 5 ➝ 33
 * - 转换 #2：33 ➝ 3 + 3 ➝ 6
 * 因此，结果整数为 6 。
 *
 * 提示：
 * 1 <= s.length <= 100
 * 1 <= k <= 10
 * s 由小写英文字母组成
 *
 * @author Garden
 * @date: 2023/9/29 21:29
 */
public class Solution286 {

    public int getLucky(String s, int k) {
        int[] arr = new int[26];
        for (int i = 0; i < 26; i++) {
            arr[i] = i + 1;
        }
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < s.length(); i++) {
            sb.append(arr[s.charAt(i) - 'a']);
        }
        for (int i = 0; i < k; i++) {
            sb = sum(sb);
        }
        return Integer.parseInt(sb.toString());
    }

    public StringBuffer sum (StringBuffer sb) {
        int sum = 0;
        for (int i = 0; i < sb.length(); i++) {
            sum += Integer.parseInt(String.valueOf(sb.charAt(i)));
        }
        return sb.delete(0, sb.length()).append(sum);
    }

    public static void main(String[] args) {
        Solution286 solution286 = new Solution286();
        System.out.println(solution286.getLucky("iiii", 1));
    }

}
