package 加一;

import java.util.Stack;

/**
 * 给定一个由 整数 组成的 非空 数组所表示的非负整数，在该数的基础上加一。
 * 最高位数字存放在数组的首位， 数组中每个元素只存储单个数字。
 * 你可以假设除了整数 0 之外，这个整数不会以零开头。
 *
 * 示例1：
 * 输入：digits = [1,2,3]
 * 输出：[1,2,4]
 * 解释：输入数组表示数字 123。
 *
 * 示例2:
 * 输入：digits = [4,3,2,1]
 * 输出：[4,3,2,2]
 * 解释：输入数组表示数字 4321
 *
 * 示例3：
 * 输入：digits = [0]
 * 输出：[1]
 *
 * 提示：
 * 1 <= digits.length <= 100
 * 0 <= digits[i] <= 9
 *
 * @author Garden
 * @date: 2023/2/13 20:41
 *
 * 后续优化：https://leetcode.cn/problems/plus-one/submissions/402083044/
 *
 */
public class Solution81 {

    public int[] plusOne(int[] digits) {
        // 特殊情况：数组只有一个元素且为0
        if (digits.length == 1 && digits[0] == 0) {
            return new int[]{1};
        }
        Stack<Integer> stack = new Stack<>();
        int e = digits[digits.length - 1] + 1;
        boolean goahead = e == 10;
        if (goahead) {
            stack.push(0);
        } else {
            stack.push(e);
        }
        for (int i = digits.length - 2; i >= 0; i--) {
            if (goahead) {
                e = digits[i] + 1;
                goahead = e == 10;
                if (goahead) {
                    stack.push(0);
                } else {
                    stack.push(e);
                }
            } else {
                stack.push(digits[i]);
            }
        }
        if (goahead) {
            stack.push(1);
        }
        int[] result = new int[stack.size()];
        for (int i = 0; i < result.length; i++) {
            result[i] = stack.pop();
        }
        return result;
    }

//    public int[] plusOne(int[] digits) {
//        // 从最后一位起，遍历数组
//        for (int i = digits.length - 1; i >= 0; i --){
//            //若最后一位不为9
//            if (digits[i] != 9){
//                digits[i]++;
//                return digits;
//            }else{
//                digits[i] = 0;
//            }
//        }
//
//        // 数组中都是9时
//        int[] new_digits = new int[digits.length + 1];
//        new_digits[0] = 1;
//        return new_digits;
//    }


    public static void main(String[] args) {
        Solution81 solution81 = new Solution81();
        int[] res1 = solution81.plusOne(new int[]{1, 2, 3});
        System.out.println("123:");
        for (int i = 0; i < res1.length; i++) {
            System.out.println(res1[i]);
        }

        int[] res2 = solution81.plusOne(new int[]{4, 3, 2, 1});
        System.out.println("4321:");
        for (int i = 0; i < res2.length; i++) {
            System.out.println(res2[i]);
        }

        int[] res3 = solution81.plusOne(new int[]{0});
        System.out.println("0:");
        for (int i = 0; i < res3.length; i++) {
            System.out.println(res3[i]);
        }

        int[] res4 = solution81.plusOne(new int[]{9, 9, 9});
        System.out.println("999:");
        for (int i = 0; i < res4.length; i++) {
            System.out.println(res4[i]);
        }

    }

}
