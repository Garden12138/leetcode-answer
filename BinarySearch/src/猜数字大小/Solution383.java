package 猜数字大小;

/**
 * 我们正在玩猜数字游戏。猜数字游戏的规则如下：
 * <p>
 * 我会从 1 到 n 随机选择一个数字。 请你猜选出的是哪个数字。
 * <p>
 * 如果你猜错了，我会告诉你，我选出的数字比你猜测的数字大了还是小了。
 * <p>
 * 你可以通过调用一个预先定义好的接口 int guess(int num) 来获取猜测结果，返回值一共有三种可能的情况：
 * <p>
 * -1：你猜的数字比我选出的数字大 （即 num > pick）。
 * 1：你猜的数字比我选出的数字小 （即 num < pick）。
 * 0：你猜的数字与我选出的数字相等。（即 num == pick）。
 * 返回我选出的数字。
 * <p>
 * 示例 1：
 * <p>
 * 输入：n = 10, pick = 6
 * 输出：6
 * 示例 2：
 * <p>
 * 输入：n = 1, pick = 1
 * 输出：1
 * 示例 3：
 * <p>
 * 输入：n = 2, pick = 1
 * 输出：1
 * <p>
 * 提示：
 * 1 <= n <= 231 - 1
 * 1 <= pick <= n
 * <p>
 * Forward declaration of guess API.
 *
 * @param num your guess
 * @author cengjiada
 * @return -1 if num is higher than the picked number
 * 1 if num is lower than the picked number
 * otherwise return 0
 * int guess(int num);
 * @date 2025/5/8
 * @description
 */
public class Solution383 extends GuessGame {

    public int guessNumber(int n) {
        int left = 1;
        int right = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (guess(mid) == 0) {
                return mid;
            } else if (guess(mid) == -1) {
                right = mid - 1;
            } else if (guess(mid) == 1) {
                left = mid + 1;
            }
        }
        return -1;

    }
}