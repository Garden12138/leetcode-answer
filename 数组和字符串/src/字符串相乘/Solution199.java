package 字符串相乘;

/**
 * 给定两个以字符串形式表示的非负整数 num1 和 num2，返回 num1 和 num2 的乘积，它们的乘积也表示为字符串形式。
 *
 * 注意：不能使用任何内置的 BigInteger 库或直接将输入转换为整数。
 *
 * 示例1：
 * 输入: num1 = "2", num2 = "3"
 * 输出: "6"
 *
 * 示例2：
 * 输入: num1 = "123", num2 = "456"
 * 输出: "56088"
 *
 * 提示：
 * 1 <= num1.length, num2.length <= 200
 * num1 和 num2 只能由数字组成。
 * num1 和 num2 都不包含任何前导零，除了数字0本身
 *
 * @author Garden
 * @date: 2023/6/17 14:42
 */
public class Solution199 {

    public String multiply(String num1, String num2) {
        if ("0".equals(num1) || "0".equals(num2)) {
            return "0";
        }
        int n1 = num1.length();
        int n2 = num2.length();
        int[] ans = new int[n1 + n2];
        for (int i = n1 - 1; i >= 0; i--) {
            int v1 = num1.charAt(i) - '0';
            for (int j = n2 - 1; j >= 0; j--) {
                int v2 = num2.charAt(j) - '0';
                int sum = ans[i + j + 1] + v1 * v2;
                ans[i + j + 1] = sum % 10;
                ans[i + j] += sum / 10;
            }
        }
        StringBuffer sb = new StringBuffer();
        for (int i = 0; i < ans.length; i++) {
            if (i == 0 && ans[i] == 0) {
                continue;
            }
            sb.append(ans[i]);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Solution199 solution199 = new Solution199();
        System.out.println(solution199.multiply("498828660196", "840477629533"));
    }

}
