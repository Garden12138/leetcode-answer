package 气球的最大数量;

/**
 *
 * 给你一个字符串 text，你需要使用 text 中的字母来拼凑尽可能多的单词 "balloon"（气球）。
 *
 * 字符串 text 中的每个字母最多只能被使用一次。请你返回最多可以拼凑出多少个单词 "balloon"。
 *
 * 示例1：
 * 输入：text = "nlaebolko"
 * 输出：1
 *
 * 示例2：
 * 输入：text = "loonbalxballpoon"
 * 输出：2
 *
 * 示例3：
 * 输入：text = "leetcode"
 * 输出：0
 *
 * 提示：
 * 1 <= text.length <= 10^4
 * text 全部由小写英文字母组成
 *
 * @author Garden
 * @date: 2023/9/27 10:36
 */
public class Solution284 {

    public int maxNumberOfBalloons(String text) {
        int ans = 0;
        int[] arr = new int[5];
        for (char c : text.toCharArray()) {
            if (c == 'b') {
                arr[0]++;
            } else if (c == 'a') {
                arr[1]++;
            } else if (c == 'l') {
                arr[2]++;
            } else if (c == 'o') {
                arr[3]++;
            } else if (c == 'n') {
                arr[4]++;
            }
        }
        arr[0]--;
        arr[1]--;
        arr[2] -= 2;
        arr[3] -= 2;
        arr[4]--;
        while (arr[0] >= 0 && arr[1] >= 0 && arr[2] >= 0 && arr[3] >= 0 && arr[4] >= 0) {
            ans++;
            arr[0]--;
            arr[1]--;
            arr[2] -= 2;
            arr[3] -= 2;
            arr[4]--;
        }
        return ans;
    }

    public static void main(String[] args) {
        Solution284 solution284 = new Solution284();
        System.out.println(solution284.maxNumberOfBalloons("nlaebolko"));
    }

}
