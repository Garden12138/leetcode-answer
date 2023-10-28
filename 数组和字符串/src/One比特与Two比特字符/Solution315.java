package One比特与Two比特字符;

/**
 * 有两种特殊字符：
 * <p>
 * 第一种字符可以用一比特 0 表示
 * 第二种字符可以用两比特（10 或 11）表示
 * 给你一个以 0 结尾的二进制数组 bits ，如果最后一个字符必须是一个一比特字符，则返回 true 。
 * <p>
 * 示例1：
 * 输入: bits = [1, 0, 0]
 * 输出: true
 * 解释: 唯一的解码方式是将其解析为一个两比特字符和一个一比特字符。
 * 所以最后一个字符是一比特字符。
 * <p>
 * 示例2：
 * 输入：bits = [1,1,1,0]
 * 输出：false
 * 解释：唯一的解码方式是将其解析为两比特字符和两比特字符。
 * 所以最后一个字符不是一比特字符。
 * <p>
 * 提示：
 * 1 <= bits.length <= 1000
 * bits[i] 为 0 或 1
 *
 * @author Garden
 * @date: 2023/10/28 14:43
 */
public class Solution315 {

    public boolean isOneBitCharacter(int[] bits) {
        int n = bits.length, lastIndex = -1;
        for (int i = 0; i < n; ) {
            lastIndex = i;
            if (bits[i] == 0) {
                i++;
            } else {
                i += 2;
            }
        }
        return lastIndex == n - 1;
    }

    public static void main(String[] args) {
        Solution315 solution315 = new Solution315();
        System.out.println(solution315.isOneBitCharacter(new int[]{1, 0, 0}));
        System.out.println(solution315.isOneBitCharacter(new int[]{1, 1, 1, 0}));
    }

}
